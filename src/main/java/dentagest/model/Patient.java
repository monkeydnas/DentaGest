package dentagest.model;

import java.time.LocalDate;

public class Patient {
    private int idPatient;
    private String nom;
    private String prenom;
    private String telephone;
    private String adresse;
    private LocalDate dateNaissance;
    private Integer idDentiste;

    public Patient() {}

    public Patient(int idPatient, String nom, String prenom, String telephone, String adresse, LocalDate dateNaissance, Integer idDentiste) {
        this.idPatient = idPatient;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.adresse = adresse;
        this.dateNaissance = dateNaissance;
        this.idDentiste = idDentiste;
    }

    public Patient(String nom, String prenom, String telephone, String adresse, LocalDate dateNaissance, Integer idDentiste) {
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.adresse = adresse;
        this.dateNaissance = dateNaissance;
        this.idDentiste = idDentiste;
    }

    public int getIdPatient() { return idPatient; }
    public void setIdPatient(int idPatient) { this.idPatient = idPatient; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }

    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }

    public LocalDate getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }

    public Integer getIdDentiste() { return idDentiste; }
    public void setIdDentiste(Integer idDentiste) { this.idDentiste = idDentiste; }

    @Override
    public String toString() {
        return nom + " " + prenom + " (" + telephone + ")";
    }
}
