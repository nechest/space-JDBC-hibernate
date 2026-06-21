package com.space.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "stage", schema = "space")
public class Stage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_stage")
    private Integer id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    protected Stage() {}

    public Stage(String name) {
        this.name = name;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return "Stage{id=%d, name='%s'}".formatted(id, name);
    }
}
