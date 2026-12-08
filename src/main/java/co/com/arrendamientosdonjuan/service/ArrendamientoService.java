package co.com.arrendamientosdonjuan.service;

import co.com.arrendamientosdonjuan.model.Contrato;
import co.com.arrendamientosdonjuan.model.Inmueble;
import co.com.arrendamientosdonjuan.model.Usuario;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Capa de servicio para administrar los datos de ejemplo.
 * Esta versión utiliza memoria; los datos se reinician al apagar la aplicación.
 */
@Service
public class ArrendamientoService {
    private final Map<Long, Inmueble> inmuebles = new LinkedHashMap<>();
    private final Map<Long, Usuario> usuarios = new LinkedHashMap<>();
    private final Map<Long, Contrato> contratos = new LinkedHashMap<>();
    private final AtomicLong inmuebleId = new AtomicLong(0);
    private final AtomicLong usuarioId = new AtomicLong(0);
    private final AtomicLong contratoId = new AtomicLong(0);

    public ArrendamientoService() {
        crearInmueble(new Inmueble(null, "Calle 10 # 20-30", "Apartamento", 950000, true));
        crearUsuario(new Usuario(null, "Usuario de prueba", "prueba@donjuan.com", "ARRENDATARIO"));
    }

    public List<Inmueble> listarInmuebles() { return new ArrayList<>(inmuebles.values()); }
    public Optional<Inmueble> buscarInmueble(Long id) { return Optional.ofNullable(inmuebles.get(id)); }
    public Inmueble crearInmueble(Inmueble inmueble) {
        inmueble.setId(inmuebleId.incrementAndGet()); inmuebles.put(inmueble.getId(), inmueble); return inmueble;
    }
    public boolean eliminarInmueble(Long id) { return inmuebles.remove(id) != null; }

    public List<Usuario> listarUsuarios() { return new ArrayList<>(usuarios.values()); }
    public Usuario crearUsuario(Usuario usuario) {
        usuario.setId(usuarioId.incrementAndGet()); usuarios.put(usuario.getId(), usuario); return usuario;
    }

    public List<Contrato> listarContratos() { return new ArrayList<>(contratos.values()); }
    public Contrato crearContrato(Contrato contrato) {
        contrato.setId(contratoId.incrementAndGet()); contratos.put(contrato.getId(), contrato); return contrato;
    }
}
