package com.space.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "capsule", schema = "space")
public class Capsule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_capsule")
    private Integer id;

    @Column(name = "max_baggage", nullable = false, precision = 10, scale = 2)
    private BigDecimal maxBaggage;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_ship", nullable = false)
    private Ship ship;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_class", nullable = false)
    private CapsuleClass capsuleClass;

    protected Capsule() {}

    public Capsule(BigDecimal maxBaggage, Ship ship, CapsuleClass capsuleClass) {
        this.maxBaggage = maxBaggage;
        this.ship = ship;
        this.capsuleClass = capsuleClass;
    }

    public Integer getId() { return id; }
    public BigDecimal getMaxBaggage() { return maxBaggage; }
    public void setMaxBaggage(BigDecimal maxBaggage) { this.maxBaggage = maxBaggage; }
    public Ship getShip() { return ship; }
    public CapsuleClass getCapsuleClass() { return capsuleClass; }

    @Override
    public String toString() {
        return "Capsule{id=%d, maxBaggage=%s}".formatted(id, maxBaggage);
    }
}
