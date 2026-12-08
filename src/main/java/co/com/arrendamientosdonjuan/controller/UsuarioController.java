package co.com.arrendamientosdonjuan.controller;

import co.com.arrendamientosdonjuan.model.Usuario;
import co.com.arrendamientosdonjuan.service.ArrendamientoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/** Endpoints REST para usuarios propietarios y arrendatarios. */
@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
    private final ArrendamientoService service;
    public UsuarioController(ArrendamientoService service) { this.service = service; }

    @GetMapping
    public List<Usuario> listar() { return service.listarUsuarios(); }

    @PostMapping
    public ResponseEntity<Usuario> crear(@Valid @RequestBody Usuario usuario) {
        return ResponseEntity.status(201).body(service.crearUsuario(usuario));
    }
}
