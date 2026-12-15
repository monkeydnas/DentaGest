
package dentagest.dao;

import dentagest.model.User;
import dentagest.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserDAO implements GenericDAO<User, Integer> {

    // Convertir ResultSet en objet User
    private User map(ResultSet r) throws SQLException {

        return new User(
            r.getInt("idUser"),
            r.getString("nom"),
            r.getString("prenom"),
            r.getString("username"),
            r.getString("motPasse"),
            r.getString("role")
        );
    }

    // Ajouter un nouvel utilisateur
    @Override
    public User save(User x) throws SQLException {

        String sql = """
            INSERT INTO users(nom, prenom, username, motPasse, role)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            p.setString(1, x.getNom());
            p.setString(2, x.getPrenom());
            p.setString(3, x.getUsername());
            p.setString(4, x.getMotPasse());
            p.setString(5, x.getRole());

            p.executeUpdate();

            try (ResultSet k = p.getGeneratedKeys()) {
                if (k.next()) {
                    x.setIdUser(k.getInt(1));
                }
            }

            return x;
        }
    }

    // Rechercher un utilisateur par ID
    @Override
    public Optional<User> findById(Integer id) throws SQLException {

        String sql = """
            SELECT * FROM users
            WHERE idUser = ?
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

    // Afficher tous les utilisateurs
    @Override
    public List<User> findAll() throws SQLException {

        List<User> users = new ArrayList<>();

        String sql = """
            SELECT * FROM users
            ORDER BY idUser
            """;

        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {

            while (r.next()) {
                users.add(map(r));
            }
        }

        return users;
    }

    // Modifier un utilisateur
    @Override
    public boolean update(User x) throws SQLException {

        String sql = """
            UPDATE users
            SET nom = ?, prenom = ?, username = ?,
                motPasse = ?, role = ?
            WHERE idUser = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, x.getNom());
            p.setString(2, x.getPrenom());
            p.setString(3, x.getUsername());
            p.setString(4, x.getMotPasse());
            p.setString(5, x.getRole());
            p.setInt(6, x.getIdUser());

            return p.executeUpdate() > 0;
        }
    }

    // Supprimer un utilisateur
    @Override
    public boolean delete(Integer id) throws SQLException {

        String sql = """
            DELETE FROM users
            WHERE idUser = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);

            return p.executeUpdate() > 0;
        }
    }

    // Vérifier les informations de connexion
    public Optional<User> authenticate(String username, String password)
            throws SQLException {

        String sql = """
            SELECT * FROM users
            WHERE username = ? AND motPasse = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, username);
            p.setString(2, password);

            try (ResultSet r = p.executeQuery()) {
                if (r.next()) {
                    return Optional.of(map(r));
                }
            }
        }

        return Optional.empty();
    }

    // Rechercher les utilisateurs par rôle
    public List<User> findByRole(String role) throws SQLException {

        List<User> users = new ArrayList<>();

        String sql = """
            SELECT * FROM users
            WHERE role = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setString(1, role);

            try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    users.add(map(r));
                }
            }
        }

        return users;
    }
}

