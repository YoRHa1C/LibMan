package libman.DAO;

import java.util.Optional;
import java.util.List;

/**
 * Generic interface for Data Access Objects.
 * Defines standard CRUD operations.
 *
 * @param <T> The type of the entity (e.g., Reader, Document).
 * @param <ID> The type of the primary key (e.g., String, Long).
 */
public interface BaseDAO<T, ID> {

    /** Finds an entity by its primary key ID. */
    Optional<T> findById(ID id);

    /** Saves a new entity or updates an existing one. */
    T save(T entity);

    /** Deletes an entity by its primary key ID. */
    void deleteById(ID id);

    /** Retrieves all entities of this type. */
    List<T> findAll();
}
