package repository;

import java.util.*;

public interface Repository<T extends Identifiable> {
    T save(T entity);
    Optional<T> findById(UUID id);
    List<T> findAll();
    boolean deleteById(UUID id);
}
