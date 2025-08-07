package udb.edu.sv.adapter.controller;

import udb.edu.sv.application.usecase.LibroUseCase;
import udb.edu.sv.domain.model.Libro;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/libros")
public class LibroController {
    private final LibroUseCase libroUseCase;

    public LibroController(LibroUseCase libroUseCase) {
        this.libroUseCase = libroUseCase;
    }

    @PostMapping
    public Libro crearLibro(@RequestBody Libro libro) {
        return libroUseCase.guardar(libro);
    }

    @GetMapping
    public List<Libro> obtenerLibros() {
        return libroUseCase.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminarLibro(@PathVariable Long id) {
        libroUseCase.eliminar(id);
    }
}