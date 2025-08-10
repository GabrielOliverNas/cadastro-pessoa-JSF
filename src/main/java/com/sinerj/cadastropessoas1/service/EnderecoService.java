package com.sinerj.cadastropessoas1.service;

import com.sinerj.cadastropessoas1.model.Endereco;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;

@Stateless
public class EnderecoService {

    @PersistenceContext(unitName = "cadastroPU")
    private EntityManager em;

    public List<Endereco> findAll() {
        TypedQuery<Endereco> query = em.createQuery("SELECT e FROM Endereco e", Endereco.class);
        return query.getResultList();
    }

    public void save(Endereco endereco) {
        if (endereco.getId() == null) {
            em.persist(endereco);
        } else {
            em.merge(endereco);
        }
    }

    public void delete(Endereco endereco) {
        Endereco toRemove = em.find(Endereco.class, endereco.getId());
        if (toRemove != null) {
            em.remove(toRemove);
        }
    }
}
