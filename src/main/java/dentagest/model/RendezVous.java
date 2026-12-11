package dentagest.model;

import java.time.LocalDate;

public class RendezVous {
    private int idRendezVous;
    private LocalDate date;
    private String heure;
    private String motif;
    private String statut;
    private int idPatient;
    private Integer idSecretaire;

    public RendezVous() {}

    public RendezVous(int idRendezVous, LocalDate date, String heure, String motif, String statut, int idPatient, Integer idSecretaire) {
        this.idRendezVous = idRendezVous;
        this.date = date;
        this.heure = heure;
        this.motif = motif;
        this.statut = statut;
        this.idPatient = idPatient;
        this.idSecretaire = idSecretaire;
    }

    public RendezVous(LocalDate date, String heure, String motif, String statut, int idPatient, Integer idSecretaire) {
        this.date = date;
        this.heure = heure;
        this.motif = motif;
        this.statut = statut;
        this.idPatient = idPatient;
        this.idSecretaire = idSecretaire;
    }

    public int getIdRendezVous() { return idRendezVous; }
    public void setIdRendezVous(int idRendezVous) { this.idRendezVous = idRendezVous; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getHeure() { return heure; }
    public void setHeure(String heure) { this.heure = heure; }

    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public int getIdPatient() { return idPatient; }
    public void setIdPatient(int idPatient) { this.idPatient = idPatient; }

    public Integer getIdSecretaire() { return idSecretaire; }
    public void setIdSecretaire(Integer idSecretaire) { this.idSecretaire = idSecretaire; }
}