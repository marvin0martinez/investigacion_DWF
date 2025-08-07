package udb.edu.sv.infrastructure.controller;

import udb.edu.sv.domain.model.Libro;
import udb.edu.sv.domain.model.port.in.LibroServicePort;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/libros")
public class LibroController {
    private final LibroServicePort libroServicePort;

    public LibroController(LibroServicePort libroServicePort) {
        this.libroServicePort = libroServicePort;
    }

    @PostMapping
    public Libro crearLibro(@RequestBody Libro libro) {
        return libroServicePort.guardar(libro);
    }

    @GetMapping
    public List<Libro> obtenerLibros() {
        return libroServicePort.listar();
    }

    @DeleteMapping("/{id}")
    public void eliminarLibro(@PathVariable Long id) {
        libroServicePort.eliminar(id);
    }
}
