package com.trainibit.labs.spring_boot_hibernate_crud_atm.model;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;

@Entity
@Table(name = "efectivo")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Efectivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double denominacion;
    private int cantidad;
    private String tipo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cajero")
    private Cajero cajero;

    // Constructores
    public Efectivo() {}

    public Efectivo(double denominacion, int cantidad, String tipo, Cajero cajero) {
        this.denominacion = denominacion;
        this.cantidad = cantidad;
        this.tipo = tipo;
        this.cajero = cajero;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public double getDenominacion() {
        return denominacion;
    }
    public void setDenominacion(double denominacion) {
        this.denominacion = denominacion;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public Cajero getCajero() {
        return cajero;
    }
    public void setCajero(Cajero cajero) {
        this.cajero = cajero;
    }
}
