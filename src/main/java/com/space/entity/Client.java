package com.space.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "client", schema = "space")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_client")
    private Integer id;

    @Column(nullable = false, length = 150)
    private String fio;

    @Column(precision = 10, scale = 2)
    private BigDecimal baggage;

    protected Client() {}

    public Client(String fio, BigDecimal baggage) {
        this.fio = fio;
        this.baggage = baggage;
    }

    public Integer getId() { return id; }
    public String getFio() { return fio; }
    public void setFio(String fio) { this.fio = fio; }
    public BigDecimal getBaggage() { return baggage; }
    public void setBaggage(BigDecimal baggage) { this.baggage = baggage; }

    @Override
    public String toString() {
        return "Client{id=%d, fio='%s', baggage=%s}".formatted(id, fio, baggage);
    }
}
