package dentagest.model;

import java.time.LocalDate;

public class Certificate {
    private int idCertificat;
    private LocalDate dateEmission;
    private int dureeRepos;
    private String motif;
    private String observations;
    private int idPatient;
    private int idDentiste;
    private int idConsultation;

    public Certificate() {}

    public Certificate(int idCertificat, LocalDate dateEmission, int dureeRepos, String motif, String observations, int idPatient, int idDentiste, int idConsultation) {
        this.idCertificat = idCertificat;
        this.dateEmission = dateEmission;
        this.dureeRepos = dureeRepos;
        this.motif = motif;
        this.observations = observations;
        this.idPatient = idPatient;
        this.idDentiste = idDentiste;
        this.idConsultation = idConsultation;
    }

    public Certificate(LocalDate dateEmission, int dureeRepos, String motif, String observations, int idPatient, int idDentiste, int idConsultation) {
        this.dateEmission = dateEmission;
        this.dureeRepos = dureeRepos;
        this.motif = motif;
        this.observations = observations;
        this.idPatient = idPatient;
        this.idDentiste = idDentiste;
        this.idConsultation = idConsultation;
    }

    public int getIdCertificat() { return idCertificat; }
    public void setIdCertificat(int idCertificat) { this.idCertificat = idCertificat; }

    public LocalDate getDateEmission() { return dateEmission; }
    public void setDateEmission(LocalDate dateEmission) { this.dateEmission = dateEmission; }

    public int getDureeRepos() { return dureeRepos; }
    public void setDureeRepos(int dureeRepos) { this.dureeRepos = dureeRepos; }

    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }

    public int getIdPatient() { return idPatient; }
    public void setIdPatient(int idPatient) { this.idPatient = idPatient; }

    public int getIdDentiste() { return idDentiste; }
    public void setIdDentiste(int idDentiste) { this.idDentiste = idDentiste; }

    public int getIdConsultation() { return idConsultation; }
    public void setIdConsultation(int idConsultation) { this.idConsultation = idConsultation; }
}
