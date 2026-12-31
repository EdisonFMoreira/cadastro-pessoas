package br.com.desafio.cadastro_pessoas.services;

import br.com.desafio.cadastro_pessoas.dto.ContatoDTO;
import br.com.desafio.cadastro_pessoas.entities.Contato;
import br.com.desafio.cadastro_pessoas.repositories.ContatoRepository;
import br.com.desafio.cadastro_pessoas.repositories.EnderecoRepository;
import br.com.desafio.cadastro_pessoas.repositories.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContatoService {

    @Autowired
    private ContatoRepository repository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    @Autowired
    private PessoaRepository pessoaRepository;

    public List<ContatoDTO> findAll(){
        List<Contato> list = repository.findAll();

        return list.stream().map(x -> new ContatoDTO(x)).toList();
    }

}
