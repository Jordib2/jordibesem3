package org.jordisem3.jordisemester3.DataLayer.repositories.Interface;

import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import java.util.Optional;
import java.util.List;

public interface CinemaRoomRepo {
    Optional<CinemaRoomEntity> findById(Long id);
    List<CinemaRoomEntity> findAll();
    CinemaRoomEntity save(CinemaRoomEntity cinemaRoomEntity);
}