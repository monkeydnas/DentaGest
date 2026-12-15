
package dentagest.dao;

import dentagest.model.RendezVous;
import dentagest.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RendezVousDAO implements GenericDAO<RendezVous, Integer> {

    // Convertir ResultSet en objet RendezVous
    private RendezVous map(ResultSet r) throws SQLException {

        int v = r.getInt("idSecretaire");
        Integer sec = r.wasNull() ? null : v;

        return new RendezVous(
            r.getInt("idRendezVous"),
            r.getDate("date").toLocalDate(),
            r.getString("heure"),
            r.getString("motif"),
            r.getString("statut"),
            r.getInt("idPatient"),
            sec
        );
    }

    // Préparer les paramètres SQL
    private void bind(PreparedStatement p, RendezVous x, boolean id)
            throws SQLException {

        p.setDate(1, Date.valueOf(x.getDate()));
        p.setString(2, x.getHeure());
        p.setString(3, x.getMotif());
        p.setString(4, x.getStatut());
        p.setInt(5, x.getIdPatient());

        if (x.getIdSecretaire() == null) {
            p.setNull(6, Types.INTEGER);
        } else {
            p.setInt(6, x.getIdSecretaire());
        }

        if (id) {
            p.setInt(7, x.getIdRendezVous());
        }
    }

    // Ajouter un nouveau rendez-vous
    @Override
    public RendezVous save(RendezVous x) throws SQLException {

        String sql = """
            INSERT INTO rendez_vous(
                date, heure, motif, statut, idPatient, idSecretaire
            )
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            bind(p, x, false);
            p.executeUpdate();

            try (ResultSet k = p.getGeneratedKeys()) {
                if (k.next()) {
                    x.setIdRendezVous(k.getInt(1));
                }
            }

            return x;
        }
    }

    // Rechercher un rendez-vous par ID
    @Override
    public Optional<RendezVous> findById(Integer id) throws SQLException {

        String sql = """
            SELECT * FROM rendez_vous
            WHERE idRendezVous = ?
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

    // Afficher tous les rendez-vous
    @Override
    public List<RendezVous> findAll() throws SQLException {

        List<RendezVous> rendezVous = new ArrayList<>();

        String sql = """
            SELECT * FROM rendez_vous
            ORDER BY date, heure
            """;

        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {

            while (r.next()) {
                rendezVous.add(map(r));
            }
        }

        return rendezVous;
    }

    // Modifier un rendez-vous
    @Override
    public boolean update(RendezVous x) throws SQLException {

        String sql = """
            UPDATE rendez_vous
            SET date = ?, heure = ?, motif = ?, statut = ?,
                idPatient = ?, idSecretaire = ?
            WHERE idRendezVous = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            bind(p, x, true);

            return p.executeUpdate() > 0;
        }
    }

    // Supprimer un rendez-vous
    @Override
    public boolean delete(Integer id) throws SQLException {

        String sql = """
            DELETE FROM rendez_vous
            WHERE idRendezVous = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);

            return p.executeUpdate() > 0;
        }
    }

    // Rechercher les rendez-vous d'un patient
    public List<RendezVous> findByPatient(int idPatient)
            throws SQLException {

        List<RendezVous> rendezVous = new ArrayList<>();

        String sql = """
            SELECT * FROM rendez_vous
            WHERE idPatient = ?
            ORDER BY date, heure
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, idPatient);

            try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    rendezVous.add(map(r));
                }
            }
        }

        return rendezVous;
    }
}

