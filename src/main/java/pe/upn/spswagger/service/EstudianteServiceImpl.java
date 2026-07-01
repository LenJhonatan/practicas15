package pe.upn.spswagger.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import pe.upn.spswagger.dto.EstudianteDTO;
import pe.upn.spswagger.exception.RecursoNoEncontradoException;
import pe.upn.spswagger.exception.ReglaNegocioException;
import model.Estudiante;
import repository.EstudianteRepository;
import seeder.EstudianteSeeder;

@Service
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository estudianteRepository;
    private final EstudianteSeeder estudianteSeeder;

    public EstudianteServiceImpl(EstudianteRepository estudianteRepository, EstudianteSeeder estudianteSeeder) {
        this.estudianteRepository = estudianteRepository;
        this.estudianteSeeder = estudianteSeeder;
    }

    @Override
    public Page<EstudianteDTO> listar(Pageable pageable) {
        return estudianteRepository.findAll(pageable).map(this::convertirADTO);
    }

    @Override
    public EstudianteDTO obtenerPorId(Long id) {
        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe un estudiante con id " + id));
        return convertirADTO(estudiante);
    }

    @Override
    public EstudianteDTO crear(EstudianteDTO estudianteDTO) {
        if (estudianteRepository.existsByDni(estudianteDTO.getDni())) {
            throw new ReglaNegocioException("Ya existe un estudiante con el dni " + estudianteDTO.getDni());
        }
        Estudiante estudiante = convertirAEntidad(estudianteDTO);
        estudiante.setId(null);
        return convertirADTO(estudianteRepository.save(estudiante));
    }

    @Override
    public EstudianteDTO actualizar(Long id, EstudianteDTO estudianteDTO) {
        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe un estudiante con id " + id));

        if (!estudiante.getDni().equals(estudianteDTO.getDni())
                && estudianteRepository.existsByDni(estudianteDTO.getDni())) {
            throw new ReglaNegocioException("Ya existe un estudiante con el dni " + estudianteDTO.getDni());
        }

        estudiante.setDni(estudianteDTO.getDni());
        estudiante.setApepaterno(estudianteDTO.getApepaterno());
        estudiante.setApematerno(estudianteDTO.getApematerno());
        estudiante.setNombres(estudianteDTO.getNombres());
        estudiante.setCorreo(estudianteDTO.getCorreo());
        return convertirADTO(estudianteRepository.save(estudiante));
    }

    @Override
    public void eliminar(Long id) {
        if (!estudianteRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No existe un estudiante con id " + id);
        }
        estudianteRepository.deleteById(id);
    }

    @Override
    public int sembrarDatosDemo() {
        int insertados = 0;
        for (Estudiante estudiante : estudianteSeeder.obtenerEstudiantesDemo()) {
            if (!estudianteRepository.existsByDni(estudiante.getDni())) {
                estudianteRepository.save(estudiante);
                insertados++;
            }
        }
        return insertados;
    }

    private EstudianteDTO convertirADTO(Estudiante estudiante) {
        return new EstudianteDTO(
                estudiante.getId(),
                estudiante.getDni(),
                estudiante.getApepaterno(),
                estudiante.getApematerno(),
                estudiante.getNombres(),
                estudiante.getCorreo());
    }

    private Estudiante convertirAEntidad(EstudianteDTO dto) {
        return new Estudiante(
                dto.getId(),
                dto.getDni(),
                dto.getApepaterno(),
                dto.getApematerno(),
                dto.getNombres(),
                dto.getCorreo());
    }
}