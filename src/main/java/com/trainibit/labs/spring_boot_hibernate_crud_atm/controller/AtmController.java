package com.trainibit.labs.spring_boot_hibernate_crud_atm.controller;

import com.trainibit.labs.spring_boot_hibernate_crud_atm.dto.CajeroRecargaRequestDTO;
import com.trainibit.labs.spring_boot_hibernate_crud_atm.service.AtmService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/sucursales")
public class AtmController {
    private static final Logger logger = LoggerFactory.getLogger(AtmController.class);

    @Autowired
    private AtmService atmService;

    // Recargar dinero según sucursal
    @PutMapping("/{sucursal_id}/cajeros")
    public ResponseEntity<Void> recargarCajerosDeSucursal(@RequestBody List<CajeroRecargaRequestDTO> cajeroRecargaRequestDTO, @PathVariable Long sucursal_id){
        try {
            atmService.recargarCajeros(sucursal_id, cajeroRecargaRequestDTO);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            logger.error(e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
}
