package pe.upn.spswagger.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import pe.upn.spswagger.dto.EstudianteDTO;

public interface EstudianteService {

    Page<EstudianteDTO> listar(Pageable pageable);

    EstudianteDTO obtenerPorId(Long id);

    EstudianteDTO crear(EstudianteDTO dto);

    EstudianteDTO actualizar(Long id, EstudianteDTO dto);

    void eliminar(Long id);

    int sembrarDatosDemo();
}