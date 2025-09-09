package com.trainibit.labs.spring_boot_hibernate_crud_atm.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sucursales")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @OneToMany(mappedBy = "sucursal", cascade = jakarta.persistence.CascadeType.ALL,  fetch = FetchType.LAZY)
    @Cascade(CascadeType.ALL)
    private List<Cajero> cajeros = new ArrayList<>();

    // Constructores
    public Sucursal() {}

    public Sucursal(String nombre) {
        this.nombre = nombre;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public List<Cajero> getCajeros() {
        return cajeros;
    }
    public void setCajeros(List<Cajero> cajeros) {
        this.cajeros = cajeros;
    }
}
