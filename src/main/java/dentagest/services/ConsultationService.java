package dentagest.service;

import dentagest.dao.ConsultationDAO;
import dentagest.model.Consultation;
import java.sql.SQLException;
import java.util.List;

public class ConsultationService extends CrudService<Consultation> {
    private final ConsultationDAO consultationDAO;
    public ConsultationService() { this(new ConsultationDAO()); }
    public ConsultationService(ConsultationDAO dao) { super(dao); this.consultationDAO = dao; }
    @Override public Consultation ajouter(Consultation c) throws SQLException { verifier(c); return super.ajouter(c); }
    @Override public boolean modifier(Consultation c) throws SQLException {
        verifier(c); if (c.getIdConsultation() <= 0) throw new IllegalArgumentException("Identifiant consultation invalide.");
        return super.modifier(c);
    }
    public List<Consultation> rechercherParPatient(int id) throws SQLException {
        if (id <= 0) throw new IllegalArgumentException("Identifiant patient invalide.");
        return consultationDAO.findByPatient(id);
    }
    private void verifier(Consultation c) {
        if (c == null || c.getDate() == null) throw new IllegalArgumentException("Consultation et date obligatoires.");
        if (c.getIdPatient() <= 0 || c.getIdDentiste() <= 0) throw new IllegalArgumentException("Patient et dentiste obligatoires.");
        if (c.getPrix() < 0) throw new IllegalArgumentException("Le prix ne peut pas être négatif.");
    }
}
