package org.example.models;

import jakarta.persistence.*;
import lombok.Data;

/** Nota de una asignatura que pertenece a un alumno. */
@Data
@Entity
@Table(name = "nota")
public class Nota {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "asignatura", nullable = false)
    private String asignatura;

    @Column(name = "valor", nullable = false)
    private Double valor;

    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "alumno_id", nullable = false)
    private Alumno alumno;

    /**
     * Devuelve la nota como texto con su asignatura, su valor y el nombre del alumno.
     *
     * @return la representación en texto de la nota
     */
    @Override
    public String toString() {
        return "Nota{" + asignatura + "=" + valor + ", alumno=" + alumno.getNombre() + "}";
    }
}