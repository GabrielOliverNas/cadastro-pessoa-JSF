package com.sinerj.cadastropessoas1.bean;

import com.sinerj.cadastropessoas1.model.Endereco;
import com.sinerj.cadastropessoas1.service.EnderecoService;

import javax.enterprise.context.SessionScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@SessionScoped
public class EnderecoBean implements Serializable {

    private Endereco endereco = new Endereco();

    @Inject
    private EnderecoService enderecoService;
    
    public void prepararNovoCadastro() {
        this.endereco = new Endereco();
    }
    
    public String voltar() {
        return "index?faces-redirect=true";
    }

    public String salvar() {
        enderecoService.save(endereco);
        endereco = new Endereco();
        return "endereco?faces-redirect=true";
    }

    public void excluir(Endereco e) {
        enderecoService.delete(e);
    }

    public List<Endereco> getEnderecos() {
        return enderecoService.findAll();
    }

    // Getters e setters

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }
}
