package org.jordisem3.jordisemester3.DataLayer;

import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CinemaRoomRepository extends JpaRepository<CinemaRoomEntity, Long> {
}
