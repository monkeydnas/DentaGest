
package dentagest.dao;

import dentagest.model.Certificate;
import dentagest.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CertificateDAO implements GenericDAO<Certificate, Integer> {

    // Convertir ResultSet en objet Certificate
    private Certificate map(ResultSet r) throws SQLException {

        return new Certificate(
            r.getInt("idCertificat"),
            r.getDate("dateEmission").toLocalDate(),
            r.getInt("dureeRepos"),
            r.getString("motif"),
            r.getString("observations"),
            r.getInt("idPatient"),
            r.getInt("idDentiste"),
            r.getInt("idConsultation")
        );
    }

    // Préparer les paramètres SQL
    private void bind(PreparedStatement p, Certificate x, boolean id)
            throws SQLException {

        p.setDate(1, Date.valueOf(x.getDateEmission()));
        p.setInt(2, x.getDureeRepos());
        p.setString(3, x.getMotif());
        p.setString(4, x.getObservations());
        p.setInt(5, x.getIdPatient());
        p.setInt(6, x.getIdDentiste());
        p.setInt(7, x.getIdConsultation());

        if (id) {
            p.setInt(8, x.getIdCertificat());
        }
    }

    // Ajouter un nouveau certificat
    @Override
    public Certificate save(Certificate x) throws SQLException {

        String sql = """
            INSERT INTO certificate(
                dateEmission, dureeRepos, motif, observations,
                idPatient, idDentiste, idConsultation
            )
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            bind(p, x, false);
            p.executeUpdate();

            try (ResultSet k = p.getGeneratedKeys()) {
                if (k.next()) {
                    x.setIdCertificat(k.getInt(1));
                }
            }

            return x;
        }
    }

    // Rechercher un certificat par ID
    @Override
    public Optional<Certificate> findById(Integer id) throws SQLException {

        String sql = "SELECT * FROM certificate WHERE idCertificat = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);

            try (ResultSet r = p.executeQuery()) {
                if (r.next()) {
                    return Optional.of(map(r));
                }
            }
        }

        return Optional.empty();
    }

    // Afficher tous les certificats
    @Override
    public List<Certificate> findAll() throws SQLException {

        List<Certificate> certificates = new ArrayList<>();

        String sql = """
            SELECT * FROM certificate
            ORDER BY dateEmission DESC
            """;

        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {

            while (r.next()) {
                certificates.add(map(r));
            }
        }

        return certificates;
    }

    // Modifier un certificat
    @Override
    public boolean update(Certificate x) throws SQLException {

        String sql = """
            UPDATE certificate
            SET dateEmission = ?, dureeRepos = ?, motif = ?,
                observations = ?, idPatient = ?, idDentiste = ?,
                idConsultation = ?
            WHERE idCertificat = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            bind(p, x, true);

            return p.executeUpdate() > 0;
        }
    }

    // Supprimer un certificat
    @Override
    public boolean delete(Integer id) throws SQLException {

        String sql = "DELETE FROM certificate WHERE idCertificat = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);

            return p.executeUpdate() > 0;
        }
    }
}

