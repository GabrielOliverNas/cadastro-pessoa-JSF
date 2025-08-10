package com.sinerj.cadastropessoas1.service;

import com.sinerj.cadastropessoas1.model.Pessoa;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

import java.util.List;
import org.hibernate.Hibernate;

@Stateless
public class PessoaService {

    @PersistenceContext(unitName = "cadastroPU")
    private EntityManager em;

    public List<Pessoa> findAll() {
        TypedQuery<Pessoa> query = em.createQuery("SELECT p FROM Pessoa p", Pessoa.class);
        List<Pessoa> pessoas = query.getResultList();
        pessoas.forEach(p -> Hibernate.initialize(p.getEnderecos()));
        return pessoas;
    }

    public void save(Pessoa pessoa) {
        if (pessoa.getId() == null) {
            em.persist(pessoa);
        } else {
            em.merge(pessoa);
        }
    }

    public void delete(Pessoa pessoa) {
        Pessoa toRemove = em.find(Pessoa.class, pessoa.getId());
        if (toRemove != null) {
            em.remove(toRemove);
        }
    }

    public Pessoa findById(Long id) {
        Pessoa p = em.find(Pessoa.class, id);
        if (p != null) {
            Hibernate.initialize(p.getEnderecos());
        }
        return p;
    }
}
