package com.sinerj.cadastropessoas1.bean;

import com.sinerj.cadastropessoas1.model.Endereco;
import com.sinerj.cadastropessoas1.model.Pessoa;
import com.sinerj.cadastropessoas1.service.PessoaService;
import com.sinerj.cadastropessoas1.service.EnderecoService;
import javax.annotation.PostConstruct;
import javax.ejb.EJB;
import javax.enterprise.context.SessionScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Named
@SessionScoped
public class PessoaBean implements Serializable {

    @EJB
    private PessoaService pessoaService;

    @EJB
    private EnderecoService enderecoService;

    private Pessoa pessoa = new Pessoa();

    private List<Pessoa> pessoas;

    private List<Endereco> todosEnderecos;

    private List<Endereco> enderecosSelecionados;

    public void prepararNovoCadastro() {
        this.pessoa = new Pessoa();
        this.enderecosSelecionados = new ArrayList<>();
    }
    
    public String voltar() {
        return "index?faces-redirect=true";
    }
    
    public String getEnderecosFormatados(Pessoa pessoa) {
        if (pessoa.getEnderecos() == null || pessoa.getEnderecos().isEmpty()) {
            return "";
        }
        return pessoa.getEnderecos()
                     .stream()
                     .map(Endereco::getLogradouro)
                     .collect(Collectors.joining(", "));
    }

    @PostConstruct
    public void init() {
        pessoas = pessoaService.findAll();
        todosEnderecos = enderecoService.findAll();
        enderecosSelecionados = new ArrayList<>();
    }

    public String salvar() {
        pessoa.setEnderecos(new HashSet<>(enderecosSelecionados));
        pessoaService.save(pessoa);
        pessoas = pessoaService.findAll();
        pessoa = new Pessoa();
        enderecosSelecionados.clear();
        return "index?faces-redirect=true";
    }


    public void editar(Pessoa p) {
        this.pessoa = p;
        this.enderecosSelecionados = new ArrayList<>(p.getEnderecos());
    }

    public void excluir(Pessoa p) {
        pessoaService.delete(p);
        pessoas = pessoaService.findAll();
    }

    // Getters e Setters

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    public List<Pessoa> getPessoas() {
        return pessoas;
    }

    public List<Endereco> getTodosEnderecos() {
        return todosEnderecos;
    }

    public void setTodosEnderecos(List<Endereco> todosEnderecos) {
        this.todosEnderecos = todosEnderecos;
    }

    public List<Endereco> getEnderecosSelecionados() {
        return enderecosSelecionados;
    }

    public void setEnderecosSelecionados(List<Endereco> enderecosSelecionados) {
        this.enderecosSelecionados = enderecosSelecionados;
    }
}
