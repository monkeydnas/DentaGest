
package dentagest.dao;

import dentagest.model.Consultation;
import dentagest.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ConsultationDAO implements GenericDAO<Consultation, Integer> {

    // Convertir ResultSet en objet Consultation
    private Consultation map(ResultSet r) throws SQLException {

        int v = r.getInt("idRendezVous");
        Integer rdv = r.wasNull() ? null : v;

        return new Consultation(
            r.getInt("idConsultation"),
            r.getDate("date").toLocalDate(),
            r.getString("motif"),
            r.getString("diagnostic"),
            r.getString("description"),
            r.getDouble("prix"),
            r.getInt("idPatient"),
            r.getInt("idDentiste"),
            rdv
        );
    }

    // Préparer les paramètres SQL
    private void bind(PreparedStatement p, Consultation x, boolean id)
            throws SQLException {

        p.setDate(1, Date.valueOf(x.getDate()));
        p.setString(2, x.getMotif());
        p.setString(3, x.getDiagnostic());
        p.setString(4, x.getDescription());
        p.setDouble(5, x.getPrix());
        p.setInt(6, x.getIdPatient());
        p.setInt(7, x.getIdDentiste());

        if (x.getIdRendezVous() == null) {
            p.setNull(8, Types.INTEGER);
        } else {
            p.setInt(8, x.getIdRendezVous());
        }

        if (id) {
            p.setInt(9, x.getIdConsultation());
        }
    }

    // Ajouter une nouvelle consultation
    @Override
    public Consultation save(Consultation x) throws SQLException {

        String sql = """
            INSERT INTO consultations(
                date, motif, diagnostic, description,
                prix, idPatient, idDentiste, idRendezVous
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            bind(p, x, false);
            p.executeUpdate();

            try (ResultSet k = p.getGeneratedKeys()) {
                if (k.next()) {
                    x.setIdConsultation(k.getInt(1));
                }
            }

            return x;
        }
    }

    // Rechercher une consultation par ID
    @Override
    public Optional<Consultation> findById(Integer id) throws SQLException {

        String sql = """
            SELECT * FROM consultations
            WHERE idConsultation = ?
            """;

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

    // Afficher toutes les consultations
    @Override
    public List<Consultation> findAll() throws SQLException {

        List<Consultation> consultations = new ArrayList<>();

        String sql = """
            SELECT * FROM consultations
            ORDER BY date DESC
            """;

        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {

            while (r.next()) {
                consultations.add(map(r));
            }
        }

        return consultations;
    }

    // Modifier une consultation
    @Override
    public boolean update(Consultation x) throws SQLException {

        String sql = """
            UPDATE consultations
            SET date = ?, motif = ?, diagnostic = ?, description = ?,
                prix = ?, idPatient = ?, idDentiste = ?, idRendezVous = ?
            WHERE idConsultation = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            bind(p, x, true);

            return p.executeUpdate() > 0;
        }
    }

    // Supprimer une consultation
    @Override
    public boolean delete(Integer id) throws SQLException {

        String sql = """
            DELETE FROM consultations
            WHERE idConsultation = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);

            return p.executeUpdate() > 0;
        }
    }

    // Rechercher les consultations d'un patient
    public List<Consultation> findByPatient(int idPatient)
            throws SQLException {

        List<Consultation> consultations = new ArrayList<>();

        String sql = """
            SELECT * FROM consultations
            WHERE idPatient = ?
            ORDER BY date DESC
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, idPatient);

            try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    consultations.add(map(r));
                }
            }
        }

        return consultations;
    }
}

