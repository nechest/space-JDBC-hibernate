package com.space.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "test_result", schema = "space")
public class TestResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_result")
    private Integer id;

    @Column(nullable = false)
    private LocalDate date;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_client", nullable = false)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_stage", nullable = false)
    private Stage stage;

    protected TestResult() {}

    public TestResult(LocalDate date, Client client, Stage stage) {
        this.date = date;
        this.client = client;
        this.stage = stage;
    }

    public Integer getId() { return id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public Client getClient() { return client; }
    public Stage getStage() { return stage; }

    @Override
    public String toString() {
        return "TestResult{id=%d, date=%s}".formatted(id, date);
    }
}
