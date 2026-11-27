package ims.entity;


import ims.enums.ReservationStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "inventory_reservations",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "order_id")
        }
)
@Getter
@Setter
@AllArgsConstructor
public class InventoryReservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id", nullable = false, unique = true)
    private String orderId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReservationStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime expiresAt;

    public void confirm() {
        validatePending();
        this.status = ReservationStatus.CONFIRMED;
    }

    public void release() {
        validatePending();
        this.status = ReservationStatus.RELEASED;
    }

    public void expire() {
        validatePending();
        this.status = ReservationStatus.EXPIRED;
    }

    private void validatePending() {
        if (this.status != ReservationStatus.PENDING) {
            throw new IllegalStateException(
                    "Reservation is not in PENDING state"
            );
        }
    }

    // Constructors, getters and setters
}

