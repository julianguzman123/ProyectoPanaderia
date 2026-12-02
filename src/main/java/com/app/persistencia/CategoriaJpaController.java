
package com.app.persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

import com.app.logica.Categoria;

public class CategoriaJpaController {

    // Fabrica de conexiones con la base de datos.
    private EntityManagerFactory emf = null;

    // Constructor: indicamos la unidad de persistencia.
    public CategoriaJpaController() {
        emf = Persistence.createEntityManagerFactory("Panaderia");
    }

    // Devuelve una nueva conexion para trabajar con la base de datos.
    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // CREAR CATEGORIA
    public void crear(Categoria categoria) {
        EntityManager em = null;

        try {
            em = getEntityManager();

            em.getTransaction().begin();

            em.persist(categoria);

            em.getTransaction().commit();

        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    // BUSCAR UNA CATEGORIA
    public Categoria buscarUno(int id) {
        EntityManager em = getEntityManager();

        try {
            return em.find(Categoria.class, id);

        } finally {
            em.close();
        }
    }

    // BUSCAR TODAS LAS CATEGORIAS
    public List<Categoria> buscarTodos() {
        EntityManager em = getEntityManager();

        try {
            return em.createQuery(
                "SELECT c FROM Categoria c", Categoria.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    // EDITAR CATEGORIA
    public void editar(Categoria categoria) {
        EntityManager em = getEntityManager();

        try {
            em.getTransaction().begin();

            em.merge(categoria);

            em.getTransaction().commit();

        } finally {
            em.close();
        }
    }

    // ELIMINAR CATEGORIA
    public void eliminar(int id) {
        EntityManager em = getEntityManager();

        try {
            em.getTransaction().begin();

            Categoria categoria = em.find(Categoria.class, id);

            if (categoria != null) {
                em.remove(categoria);
            }

            em.getTransaction().commit();

        } finally {
            em.close();
        }
    }

    // BUSCAR CATEGORIA POR NOMBRE
    public List<Categoria> buscarPorNombreCategoria(String nombre) {
        EntityManager em = getEntityManager();

        try {
            return em.createQuery(
                "SELECT c FROM Categoria c WHERE LOWER(c.nombre) LIKE LOWER(:nombre)",
                Categoria.class
            )
            .setParameter("nombre", "%" + nombre + "%")
            .getResultList();

        } finally {
            em.close();
        }
    }
}
