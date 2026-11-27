package ims.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "inventory", uniqueConstraints = {@UniqueConstraint(columnNames = {"product_id", "warehouse_id"})})
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_id", nullable = false)
    private Warehouse warehouse;

    @Column(nullable = false)
    private int totalQuantity;

    @Column(nullable = false)
    private int reservedQuantity;

    public int getAvailableQuantity() {
        return totalQuantity - reservedQuantity;
    }


    public void addStock(int quantity) {
        validatePositiveQuantity(quantity);

        this.totalQuantity += quantity;
    }

    public void removeStock(int quantity) {
        validatePositiveQuantity(quantity);

        if (getAvailableQuantity() < quantity) {
            throw new IllegalStateException("Insufficient available inventory");
        }

        this.totalQuantity -= quantity;
    }

    public void reserveStock(int quantity) {
        validatePositiveQuantity(quantity);

        if (getAvailableQuantity() < quantity) {
            throw new IllegalStateException("Insufficient available inventory");
        }

        this.reservedQuantity += quantity;
    }

    public void releaseStock(int quantity) {
        validatePositiveQuantity(quantity);

        if (reservedQuantity < quantity) {
            throw new IllegalStateException("Cannot release more than reserved quantity");
        }

        this.reservedQuantity -= quantity;
    }

    public void confirmStock(int quantity) {
        validatePositiveQuantity(quantity);

        if (reservedQuantity < quantity) {
            throw new IllegalStateException("Cannot confirm more than reserved quantity");
        }

        this.reservedQuantity -= quantity;
        this.totalQuantity -= quantity;
    }

    private void validatePositiveQuantity(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
    }

}