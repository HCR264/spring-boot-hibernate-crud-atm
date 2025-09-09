package com.trainibit.labs.spring_boot_hibernate_crud_atm.repository;

import com.trainibit.labs.spring_boot_hibernate_crud_atm.model.Efectivo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EfectivoRepository extends JpaRepository<Efectivo, Long> {
    // Buscar los billetes por cajero
    List<Efectivo> findByCajeroId(Long cajeroId);
}
