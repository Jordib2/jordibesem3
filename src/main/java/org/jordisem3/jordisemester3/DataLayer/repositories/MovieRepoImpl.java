package org.jordisem3.jordisemester3.DataLayer.repositories;


import org.jordisem3.jordisemester3.DataLayer.MovieRepository;
import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.MovieRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public class MovieRepoImpl implements MovieRepo {

    @Autowired
    private MovieRepository movieRepository;

    @Override
    public Optional<MovieEntity> findById(String id) {
        return movieRepository.findById(id);
    }

    @Override
    public List<MovieEntity> findAll() {
        return movieRepository.findAll();
    }

    @Override
    public MovieEntity save(MovieEntity movieEntity) {
        return movieRepository.save(movieEntity);
    }
    @Override
    public void delete(MovieEntity movieEntity) {
        movieRepository.delete(movieEntity);
    }
    @Override
    public Page<MovieEntity> findAll(Pageable pageable) {
        return movieRepository.findAll(pageable); // Delegate to JPA repository
    }
}