
/*
 * Classe Moto
 * Elle hérite également de la classe abstraite Vehicule.
 */

public class Moto extends Vehicule {

    // Attribut spécifique à la moto
    private int cylindree;

    // Constructeur de la classe Moto
    public Moto(String immatriculation, String marque,
                double tarifJournalier, int cylindree) {

        // Appel du constructeur de la classe mère
        super(immatriculation, marque, tarifJournalier);

        // Initialisation de la cylindrée
        this.cylindree = cylindree;
    }

    // Redéfinition de la méthode calculerCout()
    @Override
    public double calculerCout(int nbJours) {

        // Calcul du montant normal
        double montant = tarifJournalier * nbJours;

        // Si la durée est supérieure ou égale à 5 jours
        if (nbJours >= 5) {

            // Application d'une réduction de 10 %
            montant = montant * 0.90;
        }

        return montant;
    }
}
