package org.jordisem3.jordisemester3.DataLayer.repositories.Interface;

import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.List;

public interface MovieRepo {
    Optional<MovieEntity> findById(String id);
    List<MovieEntity> findAll();
    Page<MovieEntity> findAll(Pageable pageable);
    MovieEntity save(MovieEntity movieEntity);
    void delete(MovieEntity movieEntity);
}
