package co.com.arrendamientosdonjuan.controller;

import co.com.arrendamientosdonjuan.model.Contrato;
import co.com.arrendamientosdonjuan.service.ArrendamientoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/** Endpoints REST para registrar y consultar contratos. */
@RestController
@RequestMapping("/api/contratos")
public class ContratoController {
    private final ArrendamientoService service;
    public ContratoController(ArrendamientoService service) { this.service = service; }

    @GetMapping
    public List<Contrato> listar() { return service.listarContratos(); }

    @PostMapping
    public ResponseEntity<Contrato> crear(@Valid @RequestBody Contrato contrato) {
        return ResponseEntity.status(201).body(service.crearContrato(contrato));
    }
}
