package dentagest.service;

import dentagest.dao.PatientDAO;
import dentagest.model.Patient;
import java.sql.SQLException;
import java.util.List;

public class PatientService extends CrudService<Patient> {
    private final PatientDAO patientDAO;
    public PatientService() { this(new PatientDAO()); }
    public PatientService(PatientDAO dao) { super(dao); this.patientDAO = dao; }

    @Override public Patient ajouter(Patient p) throws SQLException {
        verifier(p);
        return super.ajouter(p);
    }
    @Override public boolean modifier(Patient p) throws SQLException {
        verifier(p);
        if (p.getIdPatient() <= 0) throw new IllegalArgumentException("Identifiant patient invalide.");
        return super.modifier(p);
    }
    public List<Patient> rechercher(String motCle) throws SQLException {
        if (motCle == null || motCle.isBlank()) return afficherTous();
        return patientDAO.search(motCle.trim());
    }
    private void verifier(Patient p) {
        if (p == null) throw new IllegalArgumentException("Patient obligatoire.");
        if (vide(p.getNom()) || vide(p.getPrenom())) throw new IllegalArgumentException("Le nom et le prénom sont obligatoires.");
        if (vide(p.getTelephone())) throw new IllegalArgumentException("Le téléphone est obligatoire.");
    }
    private boolean vide(String s) { return s == null || s.isBlank(); }
}
