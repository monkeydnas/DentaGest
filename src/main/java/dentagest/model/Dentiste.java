package dentagest.model;

public class Dentiste extends User {
    public Dentiste() {
        super();
        setRole("DENTISTE");
    }

    public Dentiste(int idUser, String nom, String prenom, String username, String motPasse) {
        super(idUser, nom, prenom, username, motPasse, "DENTISTE");
    }

    public Dentiste(String nom, String prenom, String username, String motPasse) {
        super(nom, prenom, username, motPasse, "DENTISTE");
    }
}
