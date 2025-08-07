package udb.edu.sv.infrastructure.controller.repository;

import udb.edu.sv.domain.model.Libro;
import udb.edu.sv.domain.model.port.in.out.LibroRepositoryPort;
import udb.edu.sv.infrastructure.controller.repository.entity.LibroEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class JpaLibroRepositoryAdapter implements LibroRepositoryPort {
    private final JpaLibroRepository jpaLibroRepository;

    public JpaLibroRepositoryAdapter(JpaLibroRepository jpaLibroRepository) {
        this.jpaLibroRepository = jpaLibroRepository;
    }

    @Override
    public Libro save(Libro libro) {
        LibroEntity entity = new LibroEntity(libro.getId(), libro.getTitulo(), libro.getAutor());
        LibroEntity saved = jpaLibroRepository.save(entity);
        return new Libro(saved.getId(), saved.getTitulo(), saved.getAutor());
    }

    @Override
    public List<Libro> findAll() {
        return jpaLibroRepository.findAll().stream()
                .map(e -> new Libro(e.getId(), e.getTitulo(), e.getAutor()))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpaLibroRepository.deleteById(id);
    }
}
