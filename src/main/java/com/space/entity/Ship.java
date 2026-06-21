package com.space.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "ship", schema = "space")
public class Ship {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ship")
    private Integer id;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal capacity;

    @Column(nullable = false)
    private Integer quantity;

    protected Ship() {}

    public Ship(BigDecimal capacity, Integer quantity) {
        this.capacity = capacity;
        this.quantity = quantity;
    }

    public Integer getId() { return id; }
    public BigDecimal getCapacity() { return capacity; }
    public void setCapacity(BigDecimal capacity) { this.capacity = capacity; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return "Ship{id=%d, capacity=%s, quantity=%d}".formatted(id, capacity, quantity);
    }
}
