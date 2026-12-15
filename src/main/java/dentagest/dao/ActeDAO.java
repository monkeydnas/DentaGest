
package dentagest.dao;

import dentagest.model.Acte;
import dentagest.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ActeDAO implements GenericDAO<Acte, Integer> {

    // Convertir ResultSet en objet Acte
    private Acte map(ResultSet r) throws SQLException {
        return new Acte(
            r.getInt("idActe"),
            r.getString("libelle"),
            r.getString("description"),
            r.getDouble("prix"),
            r.getInt("idConsultation")
        );
    }

    // Préparer les paramètres SQL
    private void bind(PreparedStatement p, Acte x, boolean id)
            throws SQLException {

        p.setString(1, x.getLibelle());
        p.setString(2, x.getDescription());
        p.setDouble(3, x.getPrix());
        p.setInt(4, x.getIdConsultation());

        if (id) {
            p.setInt(5, x.getIdActe());
        }
    }

    // Ajouter un nouvel acte
    @Override
    public Acte save(Acte x) throws SQLException {

        String sql = """
            INSERT INTO acte(libelle, description, prix, idConsultation)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            bind(p, x, false);
            p.executeUpdate();

            try (ResultSet k = p.getGeneratedKeys()) {
                if (k.next()) {
                    x.setIdActe(k.getInt(1));
                }
            }

            return x;
        }
    }

    // Rechercher un acte par ID
    @Override
    public Optional<Acte> findById(Integer id) throws SQLException {

        String sql = "SELECT * FROM acte WHERE idActe = ?";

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

    // Afficher tous les actes
    @Override
    public List<Acte> findAll() throws SQLException {

        List<Acte> actes = new ArrayList<>();

        String sql = "SELECT * FROM acte ORDER BY idActe";

        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {

            while (r.next()) {
                actes.add(map(r));
            }
        }

        return actes;
    }

    // Modifier un acte
    @Override
    public boolean update(Acte x) throws SQLException {

        String sql = """
            UPDATE acte
            SET libelle = ?, description = ?, prix = ?, idConsultation = ?
            WHERE idActe = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            bind(p, x, true);

            return p.executeUpdate() > 0;
        }
    }

    // Supprimer un acte
    @Override
    public boolean delete(Integer id) throws SQLException {

        String sql = "DELETE FROM acte WHERE idActe = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);

            return p.executeUpdate() > 0;
        }
    }
}
