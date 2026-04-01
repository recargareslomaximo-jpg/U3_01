package mx.edu.universidad.presidentesapi.controller;

import mx.edu.universidad.presidentesapi.model.Presidente;
import mx.edu.universidad.presidentesapi.service.PresidenteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST que expone los endpoints HTTP para consultar
 * presidentes de México.
 *
 * @RestController  = @Controller + @ResponseBody (serializa a JSON automáticamente)
 * @RequestMapping  = prefijo base de todas las rutas de este controlador
 */
@RestController
@RequestMapping("/api/presidentes")
public class PresidenteController {

    // ─── Inyección de dependencias ────────────────────────────────────────────
    private final PresidenteService presidenteService;

    /**
     * Spring inyecta el servicio automáticamente por constructor
     * (inyección recomendada; no necesita @Autowired en Spring 4.3+).
     */
    public PresidenteController(PresidenteService presidenteService) {
        this.presidenteService = presidenteService;
    }

    // ─────────────────────────────────────────────────────────────────────────
    // ENDPOINT 1 — Obtener todos los presidentes
    // GET http://localhost:8080/api/presidentes
    // ─────────────────────────────────────────────────────────────────────────
    /**
     * Devuelve la lista completa de presidentes de México.
     *
     * @return 200 OK con la lista en formato JSON.
     */
    @GetMapping
    public ResponseEntity<List<Presidente>> obtenerTodos() {
        List<Presidente> presidentes = presidenteService.obtenerTodos();
        return ResponseEntity.ok(presidentes);  // HTTP 200 + body
    }

    // ─────────────────────────────────────────────────────────────────────────
    // ENDPOINT 2 — Obtener un presidente por su ID
    // GET http://localhost:8080/api/presidentes/{id}
    // Ejemplo: GET http://localhost:8080/api/presidentes/30
    // ─────────────────────────────────────────────────────────────────────────
    /**
     * Busca y devuelve un único presidente según su ID.
     *
     * @param id  variable de ruta que identifica al presidente.
     * @return 200 OK con el presidente, o 404 Not Found si no existe.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Presidente> obtenerPorId(@PathVariable int id) {
        Optional<Presidente> resultado = presidenteService.obtenerPorId(id);

        if (resultado.isPresent()) {
            return ResponseEntity.ok(resultado.get());          // HTTP 200
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)  // HTTP 404
                                .build();
        }
    }
}