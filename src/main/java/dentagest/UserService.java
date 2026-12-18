package dentagest.service;

import dentagest.dao.UserDAO;
import dentagest.exception.AuthenticationException;
import dentagest.model.User;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class UserService extends CrudService<User> {
    private final UserDAO userDAO;
    public UserService() { this(new UserDAO()); }
    public UserService(UserDAO dao) { super(dao); this.userDAO = dao; }

    public User authentifier(String username, String password) throws SQLException, AuthenticationException {
        if (username == null || username.isBlank() || password == null || password.isBlank())
            throw new AuthenticationException("Veuillez saisir le nom d'utilisateur et le mot de passe.");
        Optional<User> resultat = userDAO.authenticate(username.trim(), password);
        return resultat.orElseThrow(() -> new AuthenticationException("Nom d'utilisateur ou mot de passe incorrect."));
    }
    public List<User> rechercherParRole(String role) throws SQLException {
        if (role == null || role.isBlank()) throw new IllegalArgumentException("Le rôle est obligatoire.");
        return userDAO.findByRole(role.trim());
    }
    @Override public User ajouter(User u) throws SQLException {
        verifier(u);
        if (userDAO.findByRole(u.getRole()).stream().anyMatch(x -> x.getUsername().equalsIgnoreCase(u.getUsername())))
            throw new IllegalArgumentException("Cet utilisateur existe déjà pour ce rôle.");
        return super.ajouter(u);
    }
    @Override public boolean modifier(User u) throws SQLException {
        verifier(u); if (u.getIdUser() <= 0) throw new IllegalArgumentException("Identifiant utilisateur invalide.");
        return super.modifier(u);
    }
    private void verifier(User u) {
        if (u == null) throw new IllegalArgumentException("Utilisateur obligatoire.");
        if (vide(u.getNom()) || vide(u.getPrenom()) || vide(u.getUsername()) || vide(u.getMotPasse()) || vide(u.getRole()))
            throw new IllegalArgumentException("Tous les champs utilisateur sont obligatoires.");
    }
    private boolean vide(String s) { return s == null || s.isBlank(); }
}
