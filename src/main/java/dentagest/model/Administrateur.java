package dentagest.model;

public class Administrateur extends User {
    public Administrateur() {
        super();
        setRole("ADMINISTRATEUR");
    }

    public Administrateur(int idUser, String nom, String prenom, String username, String motPasse) {
        super(idUser, nom, prenom, username, motPasse, "ADMINISTRATEUR");
    }

    public Administrateur(String nom, String prenom, String username, String motPasse) {
        super(nom, prenom, username, motPasse, "ADMINISTRATEUR");
    }
}
