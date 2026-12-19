package br.com.desafio.cadastro_pessoas.dto;

import br.com.desafio.cadastro_pessoas.entities.Contato;
import br.com.desafio.cadastro_pessoas.entities.enums.TipoContato;

import java.io.Serializable;

public class ContatoDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /*
    id (Long), tipo (TipoContato) e
    valor (String), e recebendo
    Contato entity no construtor de cópia.
     */

    private Long id;
    private String valor;
    private TipoContato tipo;

    public ContatoDTO (){

    }

    public ContatoDTO(Long id, String valor, TipoContato contato) {
        this.id = id;
        this.valor = valor;
        this.tipo = contato;
    }

    public ContatoDTO(Contato entity) {
        this.id = entity.getId();
        this.valor = entity.getValor();
        this.tipo = entity.getTipo();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    public TipoContato getTipo() {
        return tipo;
    }

    public void setTipo(TipoContato tipo) {
        this.tipo = tipo;
    }
}
