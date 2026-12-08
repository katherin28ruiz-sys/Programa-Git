package co.com.arrendamientosdonjuan.controller;

import co.com.arrendamientosdonjuan.model.Inmueble;
import co.com.arrendamientosdonjuan.service.ArrendamientoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/** Endpoints REST para consultar y administrar inmuebles. */
@RestController
@RequestMapping("/api/inmuebles")
public class InmuebleController {
    private final ArrendamientoService service;
    public InmuebleController(ArrendamientoService service) { this.service = service; }

    @GetMapping
    public List<Inmueble> listar() { return service.listarInmuebles(); }

    @GetMapping("/{id}")
    public ResponseEntity<Inmueble> buscar(@PathVariable Long id) {
        return service.buscarInmueble(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Inmueble> crear(@Valid @RequestBody Inmueble inmueble) {
        return ResponseEntity.status(201).body(service.crearInmueble(inmueble));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        return service.eliminarInmueble(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
