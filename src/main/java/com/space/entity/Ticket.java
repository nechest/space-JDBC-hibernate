package com.space.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "ticket", schema = "space")
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ticket")
    private Integer id;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(name = "purchase_date", nullable = false, columnDefinition = "TIMESTAMPTZ")
    private OffsetDateTime purchaseDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_client", nullable = false)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_flight", nullable = false)
    private Flight flight;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_capsule", nullable = false)
    private Capsule capsule;

    protected Ticket() {}

    public Ticket(BigDecimal price, Client client, Flight flight, Capsule capsule) {
        this.price = price;
        this.client = client;
        this.flight = flight;
        this.capsule = capsule;
        this.purchaseDate = OffsetDateTime.now();
    }

    public Integer getId() { return id; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public OffsetDateTime getPurchaseDate() { return purchaseDate; }
    public Client getClient() { return client; }
    public Flight getFlight() { return flight; }
    public Capsule getCapsule() { return capsule; }

    @Override
    public String toString() {
        return "Ticket{id=%d, price=%s, purchaseDate=%s}".formatted(id, price, purchaseDate);
    }
}
