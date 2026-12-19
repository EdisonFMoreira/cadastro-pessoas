package br.com.desafio.cadastro_pessoas.dto;

import br.com.desafio.cadastro_pessoas.entities.Endereco;

import java.io.Serializable;

public class EnderecoDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String cep;
    private String rua;
    private String numero;
    private String cidade;

    public EnderecoDTO (){

    }

    public EnderecoDTO(Long id, String cep, String rua, String cidade, String numero) {
        this.id = id;
        this.cep = cep;
        this.rua = rua;
        this.cidade = cidade;
        this.numero = numero;
    }

    public EnderecoDTO(Endereco entity) {
        this.id = entity.getId();
        this.cep = entity.getCep();
        this.rua = entity.getRua();
        this.numero = entity.getNumero();
        this.cidade = entity.getCidade();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
}
