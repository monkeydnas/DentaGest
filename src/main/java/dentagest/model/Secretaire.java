package dentagest.model;

public class Secretaire extends User {
    public Secretaire() {
        super();
        setRole("SECRETAIRE");
    }

    public Secretaire(int idUser, String nom, String prenom, String username, String motPasse) {
        super(idUser, nom, prenom, username, motPasse, "SECRETAIRE");
    }

    public Secretaire(String nom, String prenom, String username, String motPasse) {
        super(nom, prenom, username, motPasse, "SECRETAIRE");
    }
}