package udb.edu.sv.application.usecase;

import udb.edu.sv.domain.model.Libro;
import udb.edu.sv.domain.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroUseCase {
    private final LibroRepository libroRepository;

    public LibroUseCase(LibroRepository libroRepository) {
        this.libroRepository = libroRepository;
    }

    public Libro guardar(Libro libro) {
        return libroRepository.save(libro);
    }

    public List<Libro> listar() {
        return libroRepository.findAll();
    }

    public void eliminar(Long id) {
        libroRepository.deleteById(id);
    }
}

