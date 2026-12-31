package br.com.desafio.cadastro_pessoas.services;

import br.com.desafio.cadastro_pessoas.dto.ContatoDTO;
import br.com.desafio.cadastro_pessoas.dto.EnderecoDTO;
import br.com.desafio.cadastro_pessoas.entities.Contato;
import br.com.desafio.cadastro_pessoas.entities.Endereco;
import br.com.desafio.cadastro_pessoas.repositories.ContatoRepository;
import br.com.desafio.cadastro_pessoas.repositories.EnderecoRepository;
import br.com.desafio.cadastro_pessoas.repositories.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ContatoService {

    @Autowired
    private ContatoRepository repository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    @Autowired
    private PessoaRepository pessoaRepository;

    @Transactional(readOnly = true)
    public List<ContatoDTO> findAll(){
        List<Contato> list = repository.findAll();

        return list.stream().map(x -> new ContatoDTO(x)).toList();
    }

    @Transactional(readOnly = true)
    public ContatoDTO findById(Long id){
        Optional <Contato> obj = repository.findById(id);

        Contato entity = obj.orElseThrow(() ->  new RuntimeException("Contato não encontrado! id: " + id));
        return new ContatoDTO(entity);
    }


    @Transactional
    public ContatoDTO update (Long id, ContatoDTO dto) {
        try{
            Contato entity = repository.getReferenceById(id);

            copyDtoToEntity(dto, entity);

            entity = repository.save(entity);
            return new ContatoDTO(entity);
        } catch (RuntimeException e) {
            throw new RuntimeException("Contato não encontrado! id: " + id);
        }
    }

    private void copyDtoToEntity(ContatoDTO dto, Contato entity) {
        entity.setTipo(dto.getTipo());
        entity.setValor(dto.getValor());
    }

}
