package dentagest.model;

public class Acte {
    private int idActe;
    private String libelle;
    private String description;
    private double prix;
    private int idConsultation;

    public Acte() {}

    public Acte(int idActe, String libelle, String description, double prix, int idConsultation) {
        this.idActe = idActe;
        this.libelle = libelle;
        this.description = description;
        this.prix = prix;
        this.idConsultation = idConsultation;
    }

    public Acte(String libelle, String description, double prix, int idConsultation) {
        this.libelle = libelle;
        this.description = description;
        this.prix = prix;
        this.idConsultation = idConsultation;
    }

    public int getIdActe() { return idActe; }
    public void setIdActe(int idActe) { this.idActe = idActe; }

    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public int getIdConsultation() { return idConsultation; }
    public void setIdConsultation(int idConsultation) { this.idConsultation = idConsultation; }
}
