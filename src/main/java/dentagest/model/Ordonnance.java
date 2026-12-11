package dentagest.model;

import java.time.LocalDate;

public class Ordonnance {
    private int idOrdonnance;
    private LocalDate date;
    private String medicament;
    private String posologie;
    private String duree;
    private String instructions;
    private int idPatient;
    private int idConsultation;

    public Ordonnance() {}

    public Ordonnance(int idOrdonnance, LocalDate date, String medicament, String posologie, String duree, String instructions, int idPatient, int idConsultation) {
        this.idOrdonnance = idOrdonnance;
        this.date = date;
        this.medicament = medicament;
        this.posologie = posologie;
        this.duree = duree;
        this.instructions = instructions;
        this.idPatient = idPatient;
        this.idConsultation = idConsultation;
    }

    public Ordonnance(LocalDate date, String medicament, String posologie, String duree, String instructions, int idPatient, int idConsultation) {
        this.date = date;
        this.medicament = medicament;
        this.posologie = posologie;
        this.duree = duree;
        this.instructions = instructions;
        this.idPatient = idPatient;
        this.idConsultation = idConsultation;
    }

    public int getIdOrdonnance() { return idOrdonnance; }
    public void setIdOrdonnance(int idOrdonnance) { this.idOrdonnance = idOrdonnance; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getMedicament() { return medicament; }
    public void setMedicament(String medicament) { this.medicament = medicament; }

    public String getPosologie() { return posologie; }
    public void setPosologie(String posologie) { this.posologie = posologie; }

    public String getDuree() { return duree; }
    public void setDuree(String duree) { this.duree = duree; }

    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }

    public int getIdPatient() { return idPatient; }
    public void setIdPatient(int idPatient) { this.idPatient = idPatient; }

    public int getIdConsultation() { return idConsultation; }
    public void setIdConsultation(int idConsultation) { this.idConsultation = idConsultation; }
}
