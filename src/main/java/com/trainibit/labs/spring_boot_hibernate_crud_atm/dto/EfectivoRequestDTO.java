package com.trainibit.labs.spring_boot_hibernate_crud_atm.dto;

public class EfectivoRequestDTO {

    private String tipo;
    private double denominacion;
    private int cantidad;

    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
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
}
