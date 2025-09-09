package com.trainibit.labs.spring_boot_hibernate_crud_atm.repository;

import com.trainibit.labs.spring_boot_hibernate_crud_atm.model.Cajero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CajeroRepository extends JpaRepository<Cajero, Long> {
    // Buscar cajeros por sucursal
    List<Cajero> findBySucursalId(Long sucursalId);
}
