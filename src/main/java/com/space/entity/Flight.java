package com.space.entity;

import jakarta.persistence.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "flight", schema = "space")
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_flight")
    private Integer id;

    @Column(nullable = false)
    private Integer food;

    @Column(nullable = false, length = 150)
    private String direction;

    @Column(nullable = false)
    private Integer duration;

    @Column(name = "start_date", nullable = false, columnDefinition = "TIMESTAMPTZ")
    private OffsetDateTime startDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_ship", nullable = false)
    private Ship ship;

    protected Flight() {}

    public Flight(Integer food, String direction, Integer duration, OffsetDateTime startDate, Ship ship) {
        this.food = food;
        this.direction = direction;
        this.duration = duration;
        this.startDate = startDate;
        this.ship = ship;
    }

    public Integer getId() { return id; }
    public Integer getFood() { return food; }
    public void setFood(Integer food) { this.food = food; }
    public String getDirection() { return direction; }
    public void setDirection(String direction) { this.direction = direction; }
    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
    public OffsetDateTime getStartDate() { return startDate; }
    public void setStartDate(OffsetDateTime startDate) { this.startDate = startDate; }
    public Ship getShip() { return ship; }

    @Override
    public String toString() {
        return "Flight{id=%d, direction='%s', duration=%d, start=%s}".formatted(
                id, direction, duration, startDate);
    }
}
