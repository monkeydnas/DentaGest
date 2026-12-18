package dentagest.service;

import dentagest.dao.RendezVousDAO;
import dentagest.model.RendezVous;
import java.sql.SQLException;
import java.util.List;

public class RendezVousService extends CrudService<RendezVous> {
    private final RendezVousDAO rendezVousDAO;
    public RendezVousService() { this(new RendezVousDAO()); }
    public RendezVousService(RendezVousDAO dao) { super(dao); this.rendezVousDAO = dao; }
    @Override public RendezVous ajouter(RendezVous r) throws SQLException { verifier(r); return super.ajouter(r); }
    @Override public boolean modifier(RendezVous r) throws SQLException {
        verifier(r); if (r.getIdRendezVous() <= 0) throw new IllegalArgumentException("Identifiant rendez-vous invalide.");
        return super.modifier(r);
    }
    public boolean confirmer(int id) throws SQLException {
        RendezVous r = rechercherParId(id).orElseThrow(() -> new IllegalArgumentException("Rendez-vous introuvable."));
        r.setStatut("Confirmé"); return modifier(r);
    }
    public boolean annuler(int id) throws SQLException {
        RendezVous r = rechercherParId(id).orElseThrow(() -> new IllegalArgumentException("Rendez-vous introuvable."));
        r.setStatut("Annulé"); return modifier(r);
    }
    public List<RendezVous> rechercherParPatient(int idPatient) throws SQLException {
        if (idPatient <= 0) throw new IllegalArgumentException("Identifiant patient invalide.");
        return rendezVousDAO.findByPatient(idPatient);
    }
    private void verifier(RendezVous r) {
        if (r == null || r.getDate() == null) throw new IllegalArgumentException("Rendez-vous et date obligatoires.");
        if (r.getIdPatient() <= 0) throw new IllegalArgumentException("Patient invalide.");
        if (r.getHeure() == null || r.getHeure().isBlank()) throw new IllegalArgumentException("L'heure est obligatoire.");
        if (r.getStatut() == null || r.getStatut().isBlank()) r.setStatut("En attente");
    }
}
