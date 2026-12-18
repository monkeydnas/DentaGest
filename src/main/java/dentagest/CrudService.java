package dentagest.service;

import dentagest.dao.GenericDAO;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/** Services CRUD communs aux entités du cabinet. */
public abstract class CrudService<T> {
    protected final GenericDAO<T, Integer> dao;

    protected CrudService(GenericDAO<T, Integer> dao) {
        this.dao = dao;
    }

    public T ajouter(T objet) throws SQLException {
        if (objet == null) throw new IllegalArgumentException("L'objet ne peut pas être null.");
        return dao.save(objet);
    }

    public Optional<T> rechercherParId(int id) throws SQLException {
        if (id <= 0) throw new IllegalArgumentException("L'identifiant doit être positif.");
        return dao.findById(id);
    }

    public List<T> afficherTous() throws SQLException {
        return dao.findAll();
    }

    public boolean modifier(T objet) throws SQLException {
        if (objet == null) throw new IllegalArgumentException("L'objet ne peut pas être null.");
        return dao.update(objet);
    }

    public boolean supprimer(int id) throws SQLException {
        if (id <= 0) throw new IllegalArgumentException("L'identifiant doit être positif.");
        return dao.delete(id);
    }
}
