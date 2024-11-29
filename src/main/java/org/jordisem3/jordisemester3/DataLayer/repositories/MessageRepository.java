package org.jordisem3.jordisemester3.DataLayer.repositories;

import org.jordisem3.jordisemester3.DataLayer.entity.MessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageRepository extends JpaRepository<MessageEntity, Long> {}