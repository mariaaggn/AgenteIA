package org.example.service;

import org.example.models.Alumno;
import org.example.repository.AlumnoRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;

/** Lógica de negocio de los alumnos. Cada método es una transacción. */
public class AlumnoService {
    private final SessionFactory sf;
    private final AlumnoRepository alumnoRepository;

    /**
     * Crea el servicio y su repositorio de alumnos.
     *
     * @param sf la fábrica de sesiones con la que se abren las transacciones
     */
    public AlumnoService(SessionFactory sf) {
        this.sf = sf;
        this.alumnoRepository = new AlumnoRepository(sf);
    }

    /**
     * Guarda el alumno con sus notas solo si no existe otro con el mismo nombre.
     *
     * @param alumno el alumno que se va a guardar, con sus notas
     * @return {@code true} si se ha guardado; {@code false} si ya existía un alumno con ese nombre
     * @throws IllegalArgumentException si el alumno es {@code null} o no tiene nombre
     */
    public boolean guardarAlumno(Alumno alumno) {
        if (alumno == null || alumno.getNombre() == null || alumno.getNombre().isBlank()) {
            throw new IllegalArgumentException("El alumno debe tener nombre");
        }
        Session session = sf.getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            if (!alumnoRepository.findByNombre(alumno.getNombre()).isEmpty()) {
                tx.commit();
                return false;
            }
            alumnoRepository.save(alumno);
            tx.commit();
            return true;
        } catch (RuntimeException ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }

    /**
     * Devuelve todos los alumnos con sus notas.
     *
     * @return la lista de todos los alumnos con sus notas
     */
    public List<Alumno> listarAlumnos() {
        Session session = sf.getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            List<Alumno> alumnos = alumnoRepository.findAll();
            tx.commit();
            return alumnos;
        } catch (RuntimeException ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }

    /**
     * Busca los alumnos por nombre.
     *
     * @param nombre el nombre del alumno que se busca
     * @return la lista de alumnos con ese nombre, vacía si no hay coincidencias
     * @throws IllegalArgumentException si el nombre es {@code null} o está vacío
     */
    public List<Alumno> buscarPorNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        Session session = sf.getCurrentSession();
        Transaction tx = session.beginTransaction();
        try {
            List<Alumno> alumnos = alumnoRepository.findByNombre(nombre);
            tx.commit();
            return alumnos;
        } catch (RuntimeException ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }
}