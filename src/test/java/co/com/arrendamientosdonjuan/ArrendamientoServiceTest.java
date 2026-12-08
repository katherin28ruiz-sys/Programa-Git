package co.com.arrendamientosdonjuan;

import co.com.arrendamientosdonjuan.model.Inmueble;
import co.com.arrendamientosdonjuan.service.ArrendamientoService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Pruebas unitarias sencillas de las operaciones principales del servicio. */
class ArrendamientoServiceTest {
    @Test
    void debeListarInmueblesIniciales() {
        ArrendamientoService service = new ArrendamientoService();
        assertFalse(service.listarInmuebles().isEmpty());
    }

    @Test
    void debeCrearYBuscarInmueble() {
        ArrendamientoService service = new ArrendamientoService();
        Inmueble nuevo = service.crearInmueble(new Inmueble(null, "Carrera 5 # 8-10", "Casa", 1200000, true));
        assertNotNull(nuevo.getId());
        assertTrue(service.buscarInmueble(nuevo.getId()).isPresent());
    }
}
