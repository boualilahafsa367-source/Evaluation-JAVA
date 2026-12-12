
/*
 * Classe Voiture
 * Elle hérite de la classe abstraite Vehicule.
 */

public class Voiture extends Vehicule {

    // Attribut spécifique à la voiture
    private int nbPlaces;

    // Constructeur de la classe Voiture
    public Voiture(String immatriculation, String marque,
                   double tarifJournalier, int nbPlaces) {

        // Appel du constructeur de la classe mère
        super(immatriculation, marque, tarifJournalier);

        // Initialisation de l'attribut spécifique
        this.nbPlaces = nbPlaces;
    }

    // Redéfinition de la méthode abstraite
    @Override
    public double calculerCout(int nbJours) {

        // Si la voiture possède 5 places ou moins
        if (nbPlaces <= 5) {

            return tarifJournalier * nbJours;
        }

        // Si la voiture possède plus de 5 places
        else {

            return (tarifJournalier + 50) * nbJours;
        }
    }
}

