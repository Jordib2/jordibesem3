package org.jordisem3.jordisemester3.DataLayer;

import org.jordisem3.jordisemester3.DataLayer.entity.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<MovieEntity, String> {
}
