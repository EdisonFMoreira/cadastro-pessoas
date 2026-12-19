package br.com.desafio.cadastro_pessoas.dto;

import br.com.desafio.cadastro_pessoas.entities.Contato;
import br.com.desafio.cadastro_pessoas.entities.Pessoa;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class PessoaDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String nome;
    private String email;

    private EnderecoDTO endereco;
    private List<ContatoDTO> contatos = new ArrayList<>();

    public PessoaDTO () {

    }

    public PessoaDTO(Long id, String nome, String email, EnderecoDTO endereco) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.endereco = endereco;
    }

    public PessoaDTO(Pessoa entity) {
        this.id = entity.getId();
        this.nome = entity.getNome();
        this.email = entity.getEmail();
        if (entity.getEndereco() != null) {
            this.endereco = new EnderecoDTO(entity.getEndereco());
        }
        for (Contato contato : entity.getContato()) {
            this.contatos.add(new ContatoDTO(contato));
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public EnderecoDTO getEndereco() {
        return endereco;
    }

    public void setEndereco(EnderecoDTO endereco) {
        this.endereco = endereco;
    }

    public List<ContatoDTO> getContatos() {
        return contatos;
    }
}
