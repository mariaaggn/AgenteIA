package org.example;

import org.example.models.Alumno;
import org.example.models.Nota;
import org.example.service.*;

import java.util.List;
import java.util.function.Supplier;

public class Main {
    /**
     * Punto de entrada: guarda unos alumnos de prueba, los lista y hace varias búsquedas por nombre.
     *
     * @param args argumentos de la línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        AlumnoService alumnoService = new AlumnoService(
                SessionFactoryProvider.getSessionFactory());

        System.out.println("=== Datos de prueba ===");
        guardar(alumnoService, crearAlumno("Ana", "Matemáticas", 8.5, "Lengua", 7.0));
        guardar(alumnoService, crearAlumno("Luis", "Matemáticas", 5.0, "Historia", 6.5));
        guardar(alumnoService, crearAlumno("Marta", "Inglés", 9.0, "Física", 8.0));
        guardar(alumnoService, crearAlumno("Pedro", "Química", 4.5, "Lengua", 6.0));

        System.out.println("=== Listar todos ===");
        mostrar(() -> alumnoService.listarAlumnos());

        System.out.println("=== Buscar por nombre: 'Marta' ===");
        mostrar(() -> alumnoService.buscarPorNombre("Marta"));

        System.out.println("=== Buscar por nombre: sin coincidencias ===");
        mostrar(() -> alumnoService.buscarPorNombre("Juan"));

        System.out.println("=== Buscar por nombre: texto vacío ===");
        mostrar(() -> alumnoService.buscarPorNombre(""));

        SessionFactoryProvider.getSessionFactory().close();
    }

    /**
     * Ejecuta una consulta e imprime cada elemento del resultado, o "(lista vacía)" si no hay ninguno.
     * Si la consulta se rechaza con {@link IllegalArgumentException}, imprime el motivo.
     *
     * @param consulta la consulta que se ejecuta y devuelve la lista que se muestra
     */
    private static void mostrar(Supplier<List<?>> consulta) {
        try {
            List<?> resultado = consulta.get();
            if (resultado.isEmpty()) {
                System.out.println("(lista vacía)");
            } else {
                resultado.forEach(System.out::println);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Petición rechazada: " + e.getMessage());
        }
    }

    /**
     * Crea un alumno con dos notas, sin guardarlo.
     *
     * @param nombre el nombre del alumno
     * @param asig1  la asignatura de la primera nota
     * @param valor1 el valor de la primera nota
     * @param asig2  la asignatura de la segunda nota
     * @param valor2 el valor de la segunda nota
     * @return el alumno creado con sus dos notas
     */
    private static Alumno crearAlumno(String nombre, String asig1, double valor1, String asig2, double valor2) {
        Alumno alumno = new Alumno();
        alumno.setNombre(nombre);
        alumno.addNota(crearNota(asig1, valor1));
        alumno.addNota(crearNota(asig2, valor2));
        return alumno;
    }

    /**
     * Crea una nota sin alumno asignado.
     *
     * @param asignatura la asignatura de la nota
     * @param valor      el valor de la nota
     * @return la nota creada
     */
    private static Nota crearNota(String asignatura, double valor) {
        Nota nota = new Nota();
        nota.setAsignatura(asignatura);
        nota.setValor(valor);
        return nota;
    }

    /**
     * Guarda un alumno e imprime si se ha guardado o si ya existía.
     *
     * @param alumnoService el servicio con el que se guarda el alumno
     * @param alumno        el alumno que se va a guardar
     */
    private static void guardar(AlumnoService alumnoService, Alumno alumno) {
        if (alumnoService.guardarAlumno(alumno)) {
            System.out.println("Guardado: " + alumno.getNombre());
        } else {
            System.out.println("Ya existía: " + alumno.getNombre());
        }
    }
}