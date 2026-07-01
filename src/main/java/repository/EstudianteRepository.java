package repository;

import org.springframework.data.jpa.repository.JpaRepository;
import model.Estudiante;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    boolean existsByDni(String dni);
}