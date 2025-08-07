package udb.edu.sv.domain.model.port.in;

import udb.edu.sv.domain.model.Libro;
import java.util.List;

public interface LibroServicePort {
    Libro guardar(Libro libro);
    List<Libro> listar();
    void eliminar(Long id);
}
