package dentagest.service;

import dentagest.dao.ActeDAO;
import dentagest.model.Acte;
import java.sql.SQLException;

public class ActeService extends CrudService<Acte> {
    public ActeService() { this(new ActeDAO()); }
    public ActeService(ActeDAO dao) { super(dao); }
    @Override public Acte ajouter(Acte a) throws SQLException { verifier(a); return super.ajouter(a); }
    @Override public boolean modifier(Acte a) throws SQLException {
        verifier(a); if (a.getIdActe() <= 0) throw new IllegalArgumentException("Identifiant acte invalide.");
        return super.modifier(a);
    }
    private void verifier(Acte a) {
        if (a == null || a.getLibelle() == null || a.getLibelle().isBlank()) throw new IllegalArgumentException("Le libellé de l'acte est obligatoire.");
        if (a.getIdConsultation() <= 0) throw new IllegalArgumentException("Consultation obligatoire.");
        if (a.getPrix() < 0) throw new IllegalArgumentException("Le prix ne peut pas être négatif.");
    }
}
