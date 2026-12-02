package garages;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.io.PrintStream;
import java.util.*;

/**
 * Représente une voiture qui peut être stationnée dans des garages.
 */
@RequiredArgsConstructor
@ToString
public class Voiture {

	@Getter
	@NonNull
	private final String immatriculation;
	@ToString.Exclude // On ne veut pas afficher les stationnements dans toString
	private final List<Stationnement> myStationnements = new LinkedList<>();

	/**
	 * Fait rentrer la voiture au garage
	 * Précondition : la voiture ne doit pas être déjà dans un garage
	 *
	 * @param g le garage où la voiture va stationner
	 * @throws IllegalStateException Si déjà dans un garage
	 */
	public void entreAuGarage(Garage g) throws IllegalStateException {
		// On vérifie la précondition : pas déjà dans un garage
		if (estDansUnGarage()) {
			throw new IllegalStateException("La voiture est déjà dans un garage");
		}
		Stationnement s = new Stationnement(this, g);
		myStationnements.add(s);
	}

	/**
	 * Fait sortir la voiture du garage
	 * Précondition : la voiture doit être dans un garage
	 *
	 * @throws IllegalStateException si la voiture n'est pas dans un garage
	 */
	public void sortDuGarage() throws IllegalStateException {
		// On vérifie la précondition : la voiture doit être dans un garage
		if (!estDansUnGarage()) {
			throw new IllegalStateException("La voiture n'est pas dans un garage");
		}
		// Le dernier stationnement est celui en cours : on le termine
		Stationnement dernier = myStationnements.get(myStationnements.size() - 1);
		dernier.terminer();
	}

	/**
	 * Calcule l'ensemble des garages visités par cette voiture
	 *
	 * @return l'ensemble des garages visités par cette voiture
	 */
	public Set<Garage> garagesVisites() {
		// Un Set ne contient pas de doublons : chaque garage n'apparaît qu'une fois
		// LinkedHashSet garde l'ordre des visites
		Set<Garage> resultat = new LinkedHashSet<>();
		for (Stationnement s : myStationnements) {
			resultat.add(s.getGarageVisite());
		}
		return resultat;
	}

	/**
	 * Détermine si la voiture est actuellement dans un garage
	 *
	 * @return vrai si la voiture est dans un garage, faux sinon
	 */
	public boolean estDansUnGarage() {
		// Vrai s'il y a des stationnements et que le dernier est en cours
		if (myStationnements.isEmpty()) {
			return false;
		}
		Stationnement dernier = myStationnements.get(myStationnements.size() - 1);
		return dernier.estEnCours();
	}

	/**
	 * Pour chaque garage visité, imprime le nom de ce garage suivi de la liste des
	 * stationnements dans ce garage
	 * <br>
	 * Exemple :
	 *
	 * <pre>
	 * Garage(name=Universite Champollion Albi):
	 *		Stationnement{ entree=13/11/2024, sortie=13/11/2024 }
	 * Garage(name=ISIS Castres):
	 *		Stationnement{ entree=13/11/2024, sortie=13/11/2024 }
	 *		Stationnement{ entree=13/11/2024, en cours }
	 * </pre>
	 *
	 * @param out l'endroit où imprimer (ex: System.out pour imprimer dans la
	 *            console)
	 */
	public void imprimeStationnements(PrintStream out) {
		// Pour chaque garage visité (une seule fois chacun)...
		for (Garage g : garagesVisites()) {
			out.println(g + ":");
			// ... on imprime les stationnements qui ont eu lieu dans ce garage
			for (Stationnement s : myStationnements) {
				if (s.getGarageVisite() == g) {
					out.println("\t" + s);
				}
			}
		}
	}

}