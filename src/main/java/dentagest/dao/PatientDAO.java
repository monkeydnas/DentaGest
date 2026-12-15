
package dentagest.dao;

import dentagest.model.Patient;
import dentagest.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PatientDAO implements GenericDAO<Patient, Integer> {

    // Convertir ResultSet en objet Patient
    private Patient map(ResultSet r) throws SQLException {

        Date d = r.getDate("dateNaissance");

        int n = r.getInt("idDentiste");
        Integer dent = r.wasNull() ? null : n;

        return new Patient(
            r.getInt("idPatient"),
            r.getString("nom"),
            r.getString("prenom"),
            r.getString("telephone"),
            r.getString("adresse"),
            d == null ? null : d.toLocalDate(),
            dent
        );
    }

    // Préparer les paramètres SQL
    private void bind(PreparedStatement p, Patient x, boolean id)
            throws SQLException {

        p.setString(1, x.getNom());
        p.setString(2, x.getPrenom());
        p.setString(3, x.getTelephone());
        p.setString(4, x.getAdresse());

        if (x.getDateNaissance() == null) {
            p.setNull(5, Types.DATE);
        } else {
            p.setDate(5, Date.valueOf(x.getDateNaissance()));
        }

        if (x.getIdDentiste() == null) {
            p.setNull(6, Types.INTEGER);
        } else {
            p.setInt(6, x.getIdDentiste());
        }

        if (id) {
            p.setInt(7, x.getIdPatient());
        }
    }

    // Ajouter un nouveau patient
    @Override
    public Patient save(Patient x) throws SQLException {

        String sql = """
            INSERT INTO patients(
                nom, prenom, telephone, adresse,
                dateNaissance, idDentiste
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
                    x.setIdPatient(k.getInt(1));
                }
            }

            return x;
        }
    }

    // Rechercher un patient par ID
    @Override
    public Optional<Patient> findById(Integer id) throws SQLException {

        String sql = """
            SELECT * FROM patients
            WHERE idPatient = ?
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

    // Afficher tous les patients
    @Override
    public List<Patient> findAll() throws SQLException {

        List<Patient> patients = new ArrayList<>();

        String sql = """
            SELECT * FROM patients
            ORDER BY nom, prenom
            """;

        try (Connection c = DatabaseConnection.getConnection();
             Statement s = c.createStatement();
             ResultSet r = s.executeQuery(sql)) {

            while (r.next()) {
                patients.add(map(r));
            }
        }

        return patients;
    }

    // Modifier un patient
    @Override
    public boolean update(Patient x) throws SQLException {

        String sql = """
            UPDATE patients
            SET nom = ?, prenom = ?, telephone = ?,
                adresse = ?, dateNaissance = ?, idDentiste = ?
            WHERE idPatient = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            bind(p, x, true);

            return p.executeUpdate() > 0;
        }
    }

    // Supprimer un patient
    @Override
    public boolean delete(Integer id) throws SQLException {

        String sql = """
            DELETE FROM patients
            WHERE idPatient = ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, id);

            return p.executeUpdate() > 0;
        }
    }

    // Rechercher un patient par nom, prénom ou téléphone
    public List<Patient> search(String q) throws SQLException {

        List<Patient> patients = new ArrayList<>();

        String sql = """
            SELECT * FROM patients
            WHERE nom LIKE ?
               OR prenom LIKE ?
               OR telephone LIKE ?
            """;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            String value = "%" + q + "%";

            p.setString(1, value);
            p.setString(2, value);
            p.setString(3, value);

            try (ResultSet r = p.executeQuery()) {
                while (r.next()) {
                    patients.add(map(r));
                }
            }
        }

        return patients;
    }
}
