package org.example.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/** Alumno que tiene muchas notas. */
@Data
@Entity
@Table(name = "alumno")
public class Alumno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "nombre", nullable = false)
    private String nombre;

    @OneToMany(mappedBy = "alumno", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Nota> notas = new ArrayList<>();

    /**
     * Añade una nota y actualiza los dos lados de la relación.
     *
     * @param nota la nota que se añade al alumno
     */
    public void addNota(Nota nota) {
        notas.add(nota);
        nota.setAlumno(this);
    }

    /**
     * Quita una nota y actualiza los dos lados de la relación.
     *
     * @param nota la nota que se quita del alumno
     */
    public void removeNota(Nota nota) {
        notas.remove(nota);
        nota.setAlumno(null);
    }
}