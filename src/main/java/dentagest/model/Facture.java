package dentagest.model;

import java.time.LocalDate;

public class Facture {
    private int idFacture;
    private LocalDate date;
    private double montant;
    private String descriptionFacture;
    private String statut;
    private String modeReglement;
    private int idConsultation;
    private int idPatient;
    private Integer idSecretaire;

    public Facture() {}

    public Facture(int idFacture, LocalDate date, double montant, String descriptionFacture, String statut, String modeReglement, int idConsultation, int idPatient, Integer idSecretaire) {
        this.idFacture = idFacture;
        this.date = date;
        this.montant = montant;
        this.descriptionFacture = descriptionFacture;
        this.statut = statut;
        this.modeReglement = modeReglement;
        this.idConsultation = idConsultation;
        this.idPatient = idPatient;
        this.idSecretaire = idSecretaire;
    }

    public Facture(LocalDate date, double montant, String descriptionFacture, String statut, String modeReglement, int idConsultation, int idPatient, Integer idSecretaire) {
        this.date = date;
        this.montant = montant;
        this.descriptionFacture = descriptionFacture;
        this.statut = statut;
        this.modeReglement = modeReglement;
        this.idConsultation = idConsultation;
        this.idPatient = idPatient;
        this.idSecretaire = idSecretaire;
    }

    public int getIdFacture() { return idFacture; }
    public void setIdFacture(int idFacture) { this.idFacture = idFacture; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public double getMontant() { return montant; }
    public void setMontant(double montant) { this.montant = montant; }

    public String getDescriptionFacture() { return descriptionFacture; }
    public void setDescriptionFacture(String descriptionFacture) { this.descriptionFacture = descriptionFacture; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getModeReglement() { return modeReglement; }
    public void setModeReglement(String modeReglement) { this.modeReglement = modeReglement; }

    public int getIdConsultation() { return idConsultation; }
    public void setIdConsultation(int idConsultation) { this.idConsultation = idConsultation; }

    public int getIdPatient() { return idPatient; }
    public void setIdPatient(int idPatient) { this.idPatient = idPatient; }

    public Integer getIdSecretaire() { return idSecretaire; }
    public void setIdSecretaire(Integer idSecretaire) { this.idSecretaire = idSecretaire; }
}