package udb.edu.sv.application.service;

import udb.edu.sv.domain.model.Libro;
import udb.edu.sv.domain.model.port.in.LibroServicePort;
import udb.edu.sv.domain.model.port.in.out.LibroRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroServiceImpl implements LibroServicePort {
    private final LibroRepositoryPort libroRepositoryPort;

    public LibroServiceImpl(LibroRepositoryPort libroRepositoryPort) {
        this.libroRepositoryPort = libroRepositoryPort;
    }

    @Override
    public Libro guardar(Libro libro) {
        return libroRepositoryPort.save(libro);
    }

    @Override
    public List<Libro> listar() {
        return libroRepositoryPort.findAll();
    }

    @Override
    public void eliminar(Long id) {
        libroRepositoryPort.deleteById(id);
    }
}