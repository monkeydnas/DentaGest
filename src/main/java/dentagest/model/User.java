package dentagest.model;

public class User {
    private int idUser;
    private String nom;
    private String prenom;
    private String username;
    private String motPasse;
    private String role;

    public User(){}

    public User(int idUser, String nom, String prenom, String username, String motPasse, String role) {
        this.idUser = idUser;
        this.nom = nom;
        this.prenom = prenom;
        this.username = username;
        this.motPasse = motPasse;
        this.role = role;
    }

    public User(String nom, String prenom, String username, String motPasse, String role) {
        this.nom = nom;
        this.prenom = prenom;
        this.username = username;
        this.motPasse = motPasse;
        this.role = role;
    }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getMotPasse() { return motPasse; }
    public void setMotPasse(String motPasse) { this.motPasse = motPasse; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    @Override
    public String toString() {
        return nom + " " + prenom + " (" + role + ")";
    }
}