package ims.repository;


import ims.entity.InventoryReservation;
import ims.enums.ReservationStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface InventoryReservationRepository
        extends JpaRepository<InventoryReservation, Long> {

    Optional<InventoryReservation> findByOrderId(String orderId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT r FROM InventoryReservation r " +
            "WHERE r.id = :reservationId")
    Optional<InventoryReservation> findByIdForUpdate(
            @Param("reservationId") Long reservationId
    );

    @Query("SELECT r.id FROM InventoryReservation r " +
            "WHERE r.status = :status " +
            "AND r.expiresAt <= :currentTime " +
            "ORDER BY r.expiresAt ASC")
    List<Long> findExpiredReservationIds(
            @Param("status") ReservationStatus status,
            @Param("currentTime") LocalDateTime currentTime
    );
}
