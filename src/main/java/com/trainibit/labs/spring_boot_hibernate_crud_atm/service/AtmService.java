package com.trainibit.labs.spring_boot_hibernate_crud_atm.service;

import com.trainibit.labs.spring_boot_hibernate_crud_atm.dto.CajeroRecargaRequestDTO;

import java.util.List;

public interface AtmService {

    void recargarCajeros(Long sucursalId, List<CajeroRecargaRequestDTO> request);
}
