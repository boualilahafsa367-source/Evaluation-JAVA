
/*
 * Classe Main
 * Point de départ de l'application de location de véhicules.
 */

public class Main {

    public static void main(String[] args) {

        // ==========================================
        // 1. Création des clients
        // ==========================================

        // Création de deux clients avec des données personnalisées
        Client client1 = new Client(
            1, "El Mansouri", "Lina"
        );

        Client client2 = new Client(
            2, "Benjelloun", "Adam"
        );

        // ==========================================
        // 2. Création des véhicules
        // ==========================================

        // Première voiture : 5 places, tarif 300 DH
        Voiture voiture1 = new Voiture(
            "MA-AT-204", "Dacia", 300, 5
        );

        // Deuxième voiture : 7 places, tarif 400 DH
        Voiture voiture2 = new Voiture(
            "MA-NR-305", "Hyundai", 400, 7
        );

        // Moto : 125 cm3, tarif 150 DH
        Moto moto1 = new Moto(
            "MA-SR-125", "Yamaha", 150, 125
        );

        // ==========================================
        // 3. Stockage des véhicules dans un tableau
        // ==========================================

        // Un tableau de type Vehicule peut contenir
        // des objets Voiture et Moto grâce au polymorphisme
        Vehicule[] vehicules = {
            voiture1,
            voiture2,
            moto1
        };

        // Parcourir le tableau pour afficher les véhicules
        System.out.println("===== LISTE DES VEHICULES =====");

        for (int i = 0; i < vehicules.length; i++) {

            System.out.println("\nVehicule " + (i + 1));

            vehicules[i].afficherDetails();
        }

        // ==========================================
        // 4. Création des locations
        // ==========================================

        // Chaque location associe un client à un véhicule
        // Les durées respectent les données de l'énoncé

        Location location1 = new Location(
            client1, voiture1, 3
        );

        Location location2 = new Location(
            client2, voiture2, 2
        );

        Location location3 = new Location(
            client1, moto1, 6
        );

        // ==========================================
        // 5. Stockage des locations dans un tableau
        // ==========================================

        Location[] locations = {
            location1,
            location2,
            location3
        };

        // ==========================================
        // 6. Affichage des récapitulatifs
        // ==========================================

        System.out.println("\n===== RECAPITULATIFS DES LOCATIONS =====");

        // Variable pour calculer le montant total
        double montantTotal = 0;

        // Parcourir toutes les locations
        for (int i = 0; i < locations.length; i++) {

            // Afficher les informations de la location
            locations[i].afficherRecapitulatif();

            // Ajouter le montant de la location au total
            montantTotal += locations[i].calculerMontant();
        }

        // ==========================================
        // 7. Affichage du montant total
        // ==========================================

        System.out.println("\n===== MONTANT TOTAL =====");

        System.out.printf(
            "Montant total de toutes les locations : %.2f DH%n",
            montantTotal
        );
    }
}

