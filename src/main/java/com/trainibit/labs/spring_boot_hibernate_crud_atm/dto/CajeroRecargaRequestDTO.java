package com.trainibit.labs.spring_boot_hibernate_crud_atm.dto;

import java.util.ArrayList;
import java.util.List;

public class CajeroRecargaRequestDTO {

    private Long id_cajero;
    private List<EfectivoRequestDTO> efectivo = new ArrayList<>();

    // Getters y Setters
    public Long getId_cajero() {
        return id_cajero;
    }
    public void setId_cajero(Long id_cajero) {
        this.id_cajero = id_cajero;
    }
    public List<EfectivoRequestDTO> getEfectivo() {
        return efectivo;
    }
    public void setEfectivo(List<EfectivoRequestDTO> efectivo) {
        this.efectivo = efectivo;
    }

}
