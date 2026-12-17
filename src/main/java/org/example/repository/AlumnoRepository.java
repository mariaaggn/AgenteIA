package org.example.repository;

import org.example.models.Alumno;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

/** Acceso a datos de los alumnos. No abre ni cierra transacciones. */
public class AlumnoRepository {
    private final SessionFactory sessionFactory;

    /**
     * Crea el repositorio.
     *
     * @param sessionFactory la fábrica de la que se obtiene la sesión actual
     */
    public AlumnoRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    /**
     * Guarda un alumno nuevo o actualiza uno existente.
     *
     * @param alumno el alumno que se va a guardar o actualizar
     * @return el alumno guardado o la instancia gestionada resultante de la actualización
     */
    public Alumno save(Alumno alumno) {
        Session session = this.sessionFactory.getCurrentSession();
        if (alumno.getId() != null && session.find(Alumno.class, alumno.getId()) != null) {
            return session.merge(alumno);
        }
        session.persist(alumno);
        return alumno;
    }

    /**
     * Devuelve todos los alumnos con sus notas cargadas.
     *
     * @return la lista de todos los alumnos con sus notas
     */
    public List<Alumno> findAll() {
        return this.sessionFactory.getCurrentSession()
                .createQuery("FROM Alumno a LEFT JOIN FETCH a.notas", Alumno.class)
                .getResultList();
    }

    /**
     * Busca los alumnos con ese nombre, con sus notas cargadas.
     *
     * @param nombre el nombre exacto del alumno que se busca
     * @return la lista de alumnos con ese nombre, vacía si no hay coincidencias
     */
    public List<Alumno> findByNombre(String nombre) {
        return this.sessionFactory.getCurrentSession()
                .createQuery("FROM Alumno a LEFT JOIN FETCH a.notas WHERE a.nombre = :nombre", Alumno.class)
                .setParameter("nombre", nombre)
                .getResultList();
    }
}