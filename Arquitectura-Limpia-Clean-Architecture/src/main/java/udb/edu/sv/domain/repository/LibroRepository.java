package udb.edu.sv.domain.repository;

import udb.edu.sv.domain.model.Libro;

import java.util.List;

public interface LibroRepository {
    Libro save(Libro libro);
    List<Libro> findAll();
    void deleteById(Long id);
}