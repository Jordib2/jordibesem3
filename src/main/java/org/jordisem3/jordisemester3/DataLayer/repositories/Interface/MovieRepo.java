package org.jordisem3.jordisemester3.DataLayer.repositories.Interface;

import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import java.util.Optional;
import java.util.List;

public interface MovieRepo {
    Optional<MovieEntity> findById(String id);
    List<MovieEntity> findAll();
    MovieEntity save(MovieEntity movieEntity);
    void delete(MovieEntity movieEntity);
}
