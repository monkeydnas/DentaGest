
package dentagest.dao;

import dentagest.model.Ordonnance;
import dentagest.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrdonnanceDAO implements GenericDAO<Ordonnance, Integer> {

    // Convertir ResultSet en objet Ordonnance
    private Ordonnance map(ResultSet r) throws SQLException {

        return new Ordonnance(
            r.getInt("idOrdonnance"),
            r.getDate("date").toLocalDate(),
            r.getString("medicament"),
            r.getString("posologie"),
            r.getString("duree"),
            r.getString("instructions"),
            r.getInt("idPatient"),
            r.getInt("idConsultation")
        );
    }

    // Préparer les paramètres SQL
    private void bind(PreparedStatement p, Ordonnance x, boolean id)
            throws SQLException {

        p.setDate(1, Date.valueOf(x.getDate()));
        p.setString(2, x.getMedicament());
        p.setString(3, x.getPosologie());
        p.setString(4, x.getDuree());
        p.setString(5, x.getInstructions());
        p.setInt(6, x.getIdPatient());
        p.setInt(7, x.getIdConsultation());

        if (id) {
            p.setInt(8, x.getIdOrdonnance());
        }
    }

    // Ajouter une nouvelle ordonnance
    @Override
    public Ordonnance save(Ordonnance x) throws SQLException {

        String sql = """
            INSERT INTO ordonnances(
                date, medicament, posologie, duree,
                instructions, idPatient, idConsultation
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
                    x.setIdOrdonnance(k.getInt(1));
                }
            }

            return x;
        }
    }

    // Rechercher une ordonnance par ID
    @Override
    public Optional<Ordonnance> findById(Integer id) throws SQLException {

        String sql = """
            SELECT * FROM ordonnances
            WHERE idOrdonnance = ?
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

    // Afficher toutes les ordonnances
    @Override
    public List<Ordonnance> findAll() throws SQLException {

        List<Ordonnance> ordonnances = new ArrayList<>();

        String sql = """
            SELECT * FROM ordonnances
            ORDER BY date DESC
            """;

        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {

            while (r.next()) {
                ordonnances.add(map(r));
            }
        }

        return ordonnances;
    }

    // Modifier une ordonnance
    @Override
    public boolean update(Ordonnance x) throws SQLException {

        String sql = """
            UPDATE ordonnances
            SET date = ?, medicament = ?, posologie = ?,
                duree = ?, instructions = ?, idPatient = ?,
                idConsultation = ?
            WHERE idOrdonnance = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            bind(p, x, true);

            return p.executeUpdate() > 0;
        }
    }

    // Supprimer une ordonnance
    @Override
    public boolean delete(Integer id) throws SQLException {

        String sql = """
            DELETE FROM ordonnances
            WHERE idOrdonnance = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);

            return p.executeUpdate() > 0;
        }
    }
}

