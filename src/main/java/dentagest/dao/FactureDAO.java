
package dentagest.dao;

import dentagest.model.Facture;
import dentagest.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FactureDAO implements GenericDAO<Facture, Integer> {

    // Convertir ResultSet en objet Facture
    private Facture map(ResultSet r) throws SQLException {

        int v = r.getInt("idSecretaire");
        Integer sec = r.wasNull() ? null : v;

        return new Facture(
            r.getInt("idFacture"),
            r.getDate("date").toLocalDate(),
            r.getDouble("montant"),
            r.getString("descriptionFacture"),
            r.getString("statut"),
            r.getString("modeReglement"),
            r.getInt("idConsultation"),
            r.getInt("idPatient"),
            sec
        );
    }

    // Préparer les paramètres SQL
    private void bind(PreparedStatement p, Facture x, boolean id)
            throws SQLException {

        p.setDate(1, Date.valueOf(x.getDate()));
        p.setDouble(2, x.getMontant());
        p.setString(3, x.getDescriptionFacture());
        p.setString(4, x.getStatut());
        p.setString(5, x.getModeReglement());
        p.setInt(6, x.getIdConsultation());
        p.setInt(7, x.getIdPatient());

        if (x.getIdSecretaire() == null) {
            p.setNull(8, Types.INTEGER);
        } else {
            p.setInt(8, x.getIdSecretaire());
        }

        if (id) {
            p.setInt(9, x.getIdFacture());
        }
    }

    // Ajouter une nouvelle facture
    @Override
    public Facture save(Facture x) throws SQLException {

        String sql = """
            INSERT INTO factures(
                date, montant, descriptionFacture, statut,
                modeReglement, idConsultation, idPatient, idSecretaire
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
                    x.setIdFacture(k.getInt(1));
                }
            }

            return x;
        }
    }

    // Rechercher une facture par ID
    @Override
    public Optional<Facture> findById(Integer id) throws SQLException {

        String sql = """
            SELECT * FROM factures
            WHERE idFacture = ?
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

    // Afficher toutes les factures
    @Override
    public List<Facture> findAll() throws SQLException {

        List<Facture> factures = new ArrayList<>();

        String sql = """
            SELECT * FROM factures
            ORDER BY date DESC
            """;

        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {

            while (r.next()) {
                factures.add(map(r));
            }
        }

        return factures;
    }

    // Modifier une facture
    @Override
    public boolean update(Facture x) throws SQLException {

        String sql = """
            UPDATE factures
            SET date = ?, montant = ?, descriptionFacture = ?,
                statut = ?, modeReglement = ?, idConsultation = ?,
                idPatient = ?, idSecretaire = ?
            WHERE idFacture = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            bind(p, x, true);

            return p.executeUpdate() > 0;
        }
    }

    // Supprimer une facture
    @Override
    public boolean delete(Integer id) throws SQLException {

        String sql = """
            DELETE FROM factures
            WHERE idFacture = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);

            return p.executeUpdate() > 0;
        }
    }
}
