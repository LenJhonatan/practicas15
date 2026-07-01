package controller;

import java.net.URI;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import pe.upn.spswagger.dto.EstudianteDTO;
import pe.upn.spswagger.service.EstudianteService;

@RestController
@RequestMapping("/api/estudiantes")
@Tag(name = "Estudiantes", description = "CRUD de estudiantes con paginacion de 7 en 7")
public class EstudianteController {

    private static final int TAMANO_PAGINA = 7;

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping
    @Operation(summary = "Listar estudiantes paginados (7 por pagina)")
    public ResponseEntity<Page<EstudianteDTO>> listar(
            @RequestParam(defaultValue = "0") int page) {
        Pageable pageable = PageRequest.of(page, TAMANO_PAGINA, Sort.by("id").ascending());
        return ResponseEntity.ok(estudianteService.listar(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un estudiante por su id")
    public ResponseEntity<EstudianteDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(estudianteService.obtenerPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear un nuevo estudiante")
    public ResponseEntity<EstudianteDTO> crear(
            @Valid @RequestBody EstudianteDTO estudianteDTO,
            UriComponentsBuilder uriBuilder) {
        EstudianteDTO creada = estudianteService.crear(estudianteDTO);
        URI ubicacion = uriBuilder.path("/api/estudiantes/{id}").buildAndExpand(creada.getId()).toUri();
        return ResponseEntity.created(ubicacion).body(creada);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un estudiante existente")
    public ResponseEntity<EstudianteDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody EstudianteDTO estudianteDTO) {
        return ResponseEntity.ok(estudianteService.actualizar(id, estudianteDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un estudiante por su id")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        estudianteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/seed")
    @Operation(summary = "Insertar los 20 registros demo (seeder)")
    public ResponseEntity<String> seed() {
        int insertados = estudianteService.sembrarDatosDemo();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Seeder ejecutado. Registros insertados: " + insertados);
    }
}