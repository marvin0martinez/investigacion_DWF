package udb.edu.sv.infrastructure.persistence.entity;

import org.springframework.stereotype.Component;
import udb.edu.sv.domain.model.Libro;
import udb.edu.sv.domain.repository.LibroRepository;
import udb.edu.sv.infrastructure.persistence.entity.LibroEntity;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class LibroRepositoryImpl implements LibroRepository {
    private final JpaLibroRepository jpaLibroRepository;

    public LibroRepositoryImpl(JpaLibroRepository jpaLibroRepository) {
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
