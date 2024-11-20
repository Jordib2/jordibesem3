package org.jordisem3.jordisemester3.DataLayer.repositories;

import org.jordisem3.jordisemester3.DataLayer.repositories.Interface.CinemaRoomRepo;
import org.jordisem3.jordisemester3.DataLayer.CinemaRoomRepository;
import org.jordisem3.jordisemester3.DataLayer.entity.CinemaRoomEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public class CinemaRoomRepoImpl implements CinemaRoomRepo {

    @Autowired
    private CinemaRoomRepository cinemaRoomRepository;

    @Override
    public Optional<CinemaRoomEntity> findById(Long id) {
        return cinemaRoomRepository.findById(id);
    }

    @Override
    public List<CinemaRoomEntity> findAll() {
        return cinemaRoomRepository.findAll();
    }

    @Override
    public CinemaRoomEntity save(CinemaRoomEntity cinemaRoomEntity) {
        return cinemaRoomRepository.save(cinemaRoomEntity);
    }
}