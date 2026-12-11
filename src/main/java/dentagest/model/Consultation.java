package dentagest.model;

import java.time.LocalDate;

public class Consultation {
    private int idConsultation;
    private LocalDate date;
    private String motif;
    private String diagnostic;
    private String description;
    private double prix;
    private int idPatient;
    private int idDentiste;
    private Integer idRendezVous;

    public Consultation() {}

    public Consultation(int idConsultation, LocalDate date, String motif, String diagnostic, String description, double prix, int idPatient, int idDentiste, Integer idRendezVous) {
        this.idConsultation = idConsultation;
        this.date = date;
        this.motif = motif;
        this.diagnostic = diagnostic;
        this.description = description;
        this.prix = prix;
        this.idPatient = idPatient;
        this.idDentiste = idDentiste;
        this.idRendezVous = idRendezVous;
    }

    public Consultation(LocalDate date, String motif, String diagnostic, String description, double prix, int idPatient, int idDentiste, Integer idRendezVous) {
        this.date = date;
        this.motif = motif;
        this.diagnostic = diagnostic;
        this.description = description;
        this.prix = prix;
        this.idPatient = idPatient;
        this.idDentiste = idDentiste;
        this.idRendezVous = idRendezVous;
    }

    public int getIdConsultation() { return idConsultation; }
    public void setIdConsultation(int idConsultation) { this.idConsultation = idConsultation; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public String getDiagnostic() { return diagnostic; }
    public void setDiagnostic(String diagnostic) { this.diagnostic = diagnostic; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    public int getIdPatient() { return idPatient; }
    public void setIdPatient(int idPatient) { this.idPatient = idPatient; }

    public int getIdDentiste() { return idDentiste; }
    public void setIdDentiste(int idDentiste) { this.idDentiste = idDentiste; }

    public Integer getIdRendezVous() { return idRendezVous; }
    public void setIdRendezVous(Integer idRendezVous) { this.idRendezVous = idRendezVous; }
}
