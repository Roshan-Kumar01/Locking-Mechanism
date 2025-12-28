package com.demo.locking_system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import lombok.Data;

@Entity
@Data //It generates boilerplate code such as getters, setters, toString(), equals(), and hashCode() methods for the class at compile time.
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String movieName;
    private boolean booked;

    @Version
    private int version;
}
