package com.app.persistencia;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;
import com.app.logica.Producto;

public class ProductoJpaController {

    private EntityManagerFactory emf = null;

    public ProductoJpaController() {
        emf = Persistence.createEntityManagerFactory("Panaderia");
    }

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void crear(Producto producto) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(producto);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public Producto buscarUno(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Producto.class, id);
        } finally {
            em.close();
        }
    }

    public List<Producto> buscarTodos() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT p FROM Producto p", Producto.class
            ).getResultList();
        } finally {
            em.close();
        }
    }

    public void editar(Producto producto) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(producto);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void eliminar(int id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Producto producto = em.find(Producto.class, id);

            if (producto != null) {
                em.remove(producto);
            }

            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
    
 // BUSCAR PRODUCTOS POR NOMBRE
    public List<Producto> buscarPorNombreProducto(String nombre) {
        EntityManager em = getEntityManager();

        try {
            return em.createQuery(
                "SELECT p FROM Producto p WHERE LOWER(p.nombre) LIKE LOWER(:nombre)",
                Producto.class
            )
            .setParameter("nombre", "%" + nombre + "%")
            .getResultList();

        } finally {
            em.close();
        }
    }
    
}
