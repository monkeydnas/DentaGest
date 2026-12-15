
package dentagest.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Interface générique pour les opérations CRUD.
 *
 * @param <T>  Type de l'entité
 * @param <ID> Type de l'identifiant
 */
public interface GenericDAO<T, ID> {

    // Ajouter une entité
    T save(T entity) throws SQLException;

    // Rechercher une entité par son identifiant
    Optional<T> findById(ID id) throws SQLException;

    // Récupérer toutes les entités
    List<T> findAll() throws SQLException;

    // Modifier une entité
    boolean update(T entity) throws SQLException;

    // Supprimer une entité par son identifiant
    boolean delete(ID id) throws SQLException;
}

