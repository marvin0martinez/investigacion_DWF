package udb.edu.sv.infrastructure.persistence.entity;

import org.springframework.data.jpa.repository.JpaRepository;
import udb.edu.sv.infrastructure.persistence.entity.LibroEntity;

public interface JpaLibroRepository extends JpaRepository<LibroEntity, Long> {
}
