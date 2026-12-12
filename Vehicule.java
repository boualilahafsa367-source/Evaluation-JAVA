
/*
 * Classe abstraite Vehicule
 * Elle représente le modèle général d'un véhicule.
 * Les classes Voiture et Moto vont hériter de cette classe.
 */

public abstract class Vehicule {

    // Attributs protégés accessibles par les classes filles
    protected String immatriculation;
    protected String marque;
    protected double tarifJournalier;

    // Constructeur de la classe mère
    public Vehicule(String immatriculation, String marque,
                    double tarifJournalier) {

        this.immatriculation = immatriculation;
        this.marque = marque;
        this.tarifJournalier = tarifJournalier;
    }

    // Retourner le tarif journalier du véhicule
    public double getTarifJournalier() {
        return tarifJournalier;
    }

    // Méthode abstraite : chaque type de véhicule
    // doit définir son propre calcul du coût
    public abstract double calculerCout(int nbJours);

    // Afficher les informations communes du véhicule
    public void afficherDetails() {

        System.out.println("Immatriculation : " + immatriculation);
        System.out.println("Marque : " + marque);
        System.out.println("Tarif journalier : "
                           + tarifJournalier + " DH");
    }
}
