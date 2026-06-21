package com.space.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "capsule_class", schema = "space")
public class CapsuleClass {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_class")
    private Integer id;

    @Column(name = "class_name", nullable = false, unique = true, length = 50)
    private String name;

    protected CapsuleClass() {}

    public CapsuleClass(String name) {
        this.name = name;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return "CapsuleClass{id=%d, name='%s'}".formatted(id, name);
    }
}
