package dentagest.service;

import dentagest.dao.OrdonnanceDAO;
import dentagest.model.Ordonnance;
import java.sql.SQLException;

public class OrdonnanceService extends CrudService<Ordonnance> {
    public OrdonnanceService() { this(new OrdonnanceDAO()); }
    public OrdonnanceService(OrdonnanceDAO dao) { super(dao); }
    @Override public Ordonnance ajouter(Ordonnance o) throws SQLException { verifier(o); return super.ajouter(o); }
    @Override public boolean modifier(Ordonnance o) throws SQLException {
        verifier(o); if (o.getIdOrdonnance() <= 0) throw new IllegalArgumentException("Identifiant ordonnance invalide.");
        return super.modifier(o);
    }
    private void verifier(Ordonnance o) {
        if (o == null || o.getDate() == null) throw new IllegalArgumentException("Ordonnance et date obligatoires.");
        if (o.getIdPatient() <= 0 || o.getIdConsultation() <= 0) throw new IllegalArgumentException("Patient et consultation obligatoires.");
        if (o.getMedicament() == null || o.getMedicament().isBlank()) throw new IllegalArgumentException("Le médicament est obligatoire.");
    }
}
