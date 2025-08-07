package udb.edu.sv.infrastructure.controller.repository;

import udb.edu.sv.infrastructure.controller.repository.entity.LibroEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaLibroRepository extends JpaRepository<LibroEntity, Long> {
}