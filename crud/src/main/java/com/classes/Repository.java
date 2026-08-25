package com.classes;

import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class Repository {
    @PersistenceContext
    private EntityManager em;

    @Transactional // try catch
    public personagem guardar(personagem personagem) {
        em.persist(personagem); // guarda na base de dados a variavel da class personagem
        return personagem;
    }

    @Transactional
    public void apagar(int id) {
        personagem p = em.find(personagem.class, id);
        em.remove(p);
    }

    @Transactional
    public void alterar(int id, personagem personagem) {
        personagem p = em.find(personagem.class, id);
        p.setNome(personagem.getNome());
        p.setEspecie(personagem.getEspecie());
        p.setComidaFavorita(personagem.getComidaFavorita());

    }

    @Transactional
    public personagem buscar(int id) {
        return em.find(personagem.class, id);

    }

    public List<personagem> listarTodos() {
        return em.createQuery("SELECT p FROM personagem p", personagem.class).getResultList();
    }
}
