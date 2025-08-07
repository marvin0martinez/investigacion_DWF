package udb.edu.sv.domain.model.port.in.out;

import udb.edu.sv.domain.model.Libro;
import java.util.List;

public interface LibroRepositoryPort {
    Libro save(Libro libro);
    List<Libro> findAll();
    void deleteById(Long id);
}