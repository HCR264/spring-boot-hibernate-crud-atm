package com.trainibit.labs.spring_boot_hibernate_crud_atm.service.impl;

import com.trainibit.labs.spring_boot_hibernate_crud_atm.dto.CajeroRecargaRequestDTO;
import com.trainibit.labs.spring_boot_hibernate_crud_atm.dto.EfectivoRequestDTO;
import com.trainibit.labs.spring_boot_hibernate_crud_atm.model.Cajero;
import com.trainibit.labs.spring_boot_hibernate_crud_atm.model.Efectivo;
import com.trainibit.labs.spring_boot_hibernate_crud_atm.repository.CajeroRepository;
import com.trainibit.labs.spring_boot_hibernate_crud_atm.repository.EfectivoRepository;
import com.trainibit.labs.spring_boot_hibernate_crud_atm.repository.SucursalRepository;
import com.trainibit.labs.spring_boot_hibernate_crud_atm.service.AtmService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class AtmServiceImpl implements AtmService {

    @Autowired
    private SucursalRepository sucursalRepository;
    @Autowired
    private CajeroRepository cajeroRepository;
    @Autowired
    private EfectivoRepository efectivoRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public void recargarCajeros(Long sucursalId, List<CajeroRecargaRequestDTO> request) {

        // Revisar si la sucursal existe
        if (!sucursalRepository.existsById(sucursalId)) {
            throw new RuntimeException("Sucursal " + sucursalId + " no existe");
        }

        // Recorrer cada elemento del request
        for (CajeroRecargaRequestDTO cajeroRecargaRequestDTO : request) {
            Long cajero_id = cajeroRecargaRequestDTO.getId_cajero();    // Obtiene el id del cajero

            if (!cajeroRepository.existsById(cajero_id)) {
                throw new RuntimeException("Cajero " + cajero_id + " no existe");
            }

            Optional<Cajero> cajeroOptional = cajeroRepository.findById(cajero_id);
            if (cajeroOptional.isEmpty()) {
                throw new RuntimeException("Cajero " + cajero_id + " no existe");
            }

            Cajero cajero = cajeroOptional.get();
            if (!cajero.getSucursal().getId().equals(sucursalId)) {
                throw new RuntimeException("El cajero no pertenece a la sucursal " + sucursalId);
            }

            // Obtener la lista del efectivo
            List<EfectivoRequestDTO> efectivo = cajeroRecargaRequestDTO.getEfectivo();
            List<Efectivo> efectivoCajero = efectivoRepository.findByCajeroId(cajero_id);


            // Recorrer cada elemento de la lista de efectivo
            for (EfectivoRequestDTO efectivoRequestDTO : efectivo) {

                // Recorrer cada elemento de la lista del efectivo existente
                for (Efectivo efectivoExistente : efectivoCajero) {
                    if (efectivoExistente.getDenominacion() == efectivoRequestDTO.getDenominacion()) {
                        efectivoExistente.setCantidad(efectivoExistente.getCantidad() + efectivoRequestDTO.getCantidad());
                        break;
                    }
                }

            }
            efectivoRepository.saveAll(efectivoCajero);
        }
    }

}



