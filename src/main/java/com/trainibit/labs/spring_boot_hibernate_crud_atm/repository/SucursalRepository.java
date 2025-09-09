package com.trainibit.labs.spring_boot_hibernate_crud_atm.repository;

import com.trainibit.labs.spring_boot_hibernate_crud_atm.model.Sucursal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SucursalRepository extends JpaRepository<Sucursal, Long> {
}
