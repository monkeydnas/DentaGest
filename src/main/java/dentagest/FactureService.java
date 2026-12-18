package dentagest.service;

import dentagest.dao.FactureDAO;
import dentagest.model.Facture;
import java.sql.SQLException;

public class FactureService extends CrudService<Facture> {
    public FactureService() { this(new FactureDAO()); }
    public FactureService(FactureDAO dao) { super(dao); }
    @Override public Facture ajouter(Facture f) throws SQLException { verifier(f); return super.ajouter(f); }
    @Override public boolean modifier(Facture f) throws SQLException {
        verifier(f); if (f.getIdFacture() <= 0) throw new IllegalArgumentException("Identifiant facture invalide.");
        return super.modifier(f);
    }
    public boolean rejeter(int id) throws SQLException {
        Facture f = rechercherParId(id).orElseThrow(() -> new IllegalArgumentException("Facture introuvable."));
        f.setStatut("Rejetée"); return modifier(f);
    }
    private void verifier(Facture f) {
        if (f == null || f.getDate() == null) throw new IllegalArgumentException("Facture et date obligatoires.");
        if (f.getIdConsultation() <= 0 || f.getIdPatient() <= 0) throw new IllegalArgumentException("Consultation et patient obligatoires.");
        if (f.getMontant() < 0) throw new IllegalArgumentException("Le montant ne peut pas être négatif.");
        if (f.getStatut() == null || f.getStatut().isBlank()) f.setStatut("En attente");
    }
}
