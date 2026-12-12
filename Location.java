
/*
 * Classe Location
 * Elle représente une location effectuée par un client.
 */

public class Location {

    // Durée de la location
    private int nbJours;

    // Références représentant les associations UML
    private Client client;
    private Vehicule vehicule;

    // Constructeur de la location
    public Location(Client client, Vehicule vehicule, int nbJours) {

        this.client = client;
        this.vehicule = vehicule;
        this.nbJours = nbJours;
    }

    // Calculer le montant total de la location
    public double calculerMontant() {

        // Utiliser le calcul adapté au type de véhicule
        return vehicule.calculerCout(nbJours);
    }

    // Afficher le récapitulatif complet de la location
    public void afficherRecapitulatif() {

        System.out.println("----- Recapitulatif de location -----");

        // Afficher les informations du client
        System.out.println("Client : " + client);

        // Afficher les informations du véhicule
        vehicule.afficherDetails();

        // Afficher la durée
        System.out.println("Nombre de jours : " + nbJours);

        // Afficher le montant calculé
        System.out.println("Montant total : "
                           + calculerMontant() + " DH");

        System.out.println("-------------------------------------");
    }
}
