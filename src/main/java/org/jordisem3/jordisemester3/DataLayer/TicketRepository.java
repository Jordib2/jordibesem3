package org.jordisem3.jordisemester3.DataLayer;

import org.jordisem3.jordisemester3.DataLayer.entity.TicketEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<TicketEntity, Long> {
//    List<TicketEntity> findByUserId(Long userId);
    boolean existsByCinemaRoomMovieIdAndSeatNumber(Long cinemaRoomMovieId, String seatNumber);
    @Query("SELECT SUM(t.price) FROM TicketEntity t WHERE t.purchaseTime >= :startDate AND t.purchaseTime <= :endDate")
    Double getTotalSalesInPeriod(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    @Query("SELECT MONTH(t.purchaseTime) as month, SUM(t.price) as totalSales " +
            "FROM TicketEntity t " +
            "WHERE t.purchaseTime >= :startDate AND t.purchaseTime <= :endDate " +
            "GROUP BY MONTH(t.purchaseTime) " +
            "ORDER BY MONTH(t.purchaseTime)")
    List<Object[]> getMonthlySalesInPeriod(@Param("startDate") LocalDateTime startDate,
                                           @Param("endDate") LocalDateTime endDate);
    @Query("SELECT t FROM TicketEntity t WHERE t.userId = :userId")
    List<TicketEntity> findByUserId(@Param("userId") Long userId);

}