package udb.edu.sv.domain.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Libro {
    private Long id;
    private String titulo;
    private String autor;
}