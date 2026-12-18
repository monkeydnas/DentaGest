package dentagest.service;

import dentagest.dao.CertificateDAO;
import dentagest.model.Certificate;
import java.sql.SQLException;

public class CertificateService extends CrudService<Certificate> {
    public CertificateService() { this(new CertificateDAO()); }
    public CertificateService(CertificateDAO dao) { super(dao); }
    @Override public Certificate ajouter(Certificate c) throws SQLException { verifier(c); return super.ajouter(c); }
    @Override public boolean modifier(Certificate c) throws SQLException {
        verifier(c); if (c.getIdCertificat() <= 0) throw new IllegalArgumentException("Identifiant certificat invalide.");
        return super.modifier(c);
    }
    private void verifier(Certificate c) {
        if (c == null || c.getDateEmission() == null) throw new IllegalArgumentException("Certificat et date d'émission obligatoires.");
        if (c.getIdPatient() <= 0 || c.getIdDentiste() <= 0 || c.getIdConsultation() <= 0) throw new IllegalArgumentException("Patient, dentiste et consultation obligatoires.");
        if (c.getDureeRepos() < 0) throw new IllegalArgumentException("La durée de repos ne peut pas être négative.");
    }
}
