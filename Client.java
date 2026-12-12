
/*
 * Classe Client
 * Elle représente un client de l'agence de location.
 */

public class Client {

    // Attributs privés du client
    private int id;
    private String nom;
    private String prenom;

    // Constructeur du client
    public Client(int id, String nom, String prenom) {

        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
    }

    // Redéfinition de toString()
    // Permet de retourner les informations du client
    @Override
    public String toString() {

        return "Client [id=" + id
                + ", nom=" + nom
                + ", prenom=" + prenom + "]";
    }
}
