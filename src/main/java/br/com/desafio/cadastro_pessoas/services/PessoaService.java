package br.com.desafio.cadastro_pessoas.services;

import br.com.desafio.cadastro_pessoas.dto.ContatoDTO;
import br.com.desafio.cadastro_pessoas.dto.PessoaDTO;
import br.com.desafio.cadastro_pessoas.entities.Contato;
import br.com.desafio.cadastro_pessoas.entities.Endereco;
import br.com.desafio.cadastro_pessoas.entities.Pessoa;
import br.com.desafio.cadastro_pessoas.repositories.ContatoRepository;
import br.com.desafio.cadastro_pessoas.repositories.EnderecoRepository;
import br.com.desafio.cadastro_pessoas.repositories.PessoaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository repository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    @Autowired
    private ContatoRepository contatoRepository;

    @Transactional(readOnly = true)
    public List<PessoaDTO>  findAll() {
        List<Pessoa> list = repository.findAll();

        return list.stream().map(x -> new PessoaDTO(x)).toList();
    }

    @Transactional(readOnly = true)
    public PessoaDTO findById (Long id){
        Optional <Pessoa> obj = repository.findById(id);

        Pessoa entity = obj.orElseThrow(() -> new RuntimeException("Pessoa nao encontrada! id: " + id));

        return new PessoaDTO(entity);
    }

    @Transactional
    public PessoaDTO insert(PessoaDTO dto){

        Pessoa entity = new Pessoa();

        copyDtoToEntity(dto, entity);

        entity = repository.save(entity);

        if(dto.getEndereco() != null){
            Endereco endereco = new Endereco();
            endereco.setCep(dto.getEndereco().getCep());
            endereco.setRua(dto.getEndereco().getRua());
            endereco.setNumero(dto.getEndereco().getNumero());
            endereco.setCidade(dto.getEndereco().getCidade());
            // Associa a Pessoa recém-salva ao Endereço (preenche pessoa_id)
            endereco.setPessoa(entity);
            endereco = enderecoRepository.save(endereco);
            entity.setEndereco(endereco);
        }

        for (ContatoDTO contatoDto : dto.getContatos()) {
            Contato contato = new Contato();
            contato.setTipo(contatoDto.getTipo());
            contato.setValor(contatoDto.getValor());
            // Associa a Pessoa recém-salva ao Contato (preenche pessoa_id)
            contato.setPessoa(entity);
            contato = contatoRepository.save(contato);
            entity.getContato().add(contato);
        }

        return new PessoaDTO(entity);
    }

    @Transactional
    public PessoaDTO update (Long id, PessoaDTO dto){
        try{
            Pessoa entity = repository.getReferenceById(id);
            copyDtoToEntity(dto, entity);

            if (dto.getEndereco() != null && entity.getEndereco() != null) {
                entity.getEndereco().setCep(dto.getEndereco().getCep());
                entity.getEndereco().setRua(dto.getEndereco().getRua());
                entity.getEndereco().setNumero(dto.getEndereco().getNumero());
                entity.getEndereco().setCidade(dto.getEndereco().getCidade());
                enderecoRepository.save(entity.getEndereco());
            }

            entity = repository.save(entity);
            return new PessoaDTO(entity);
        } catch (EntityNotFoundException e) {
            throw new RuntimeException("Id não encontrado: " + id);
        }
    }

    public void delete (Long id){
        if (!repository.existsById(id)){
            throw new RuntimeException("Id não encontrado: " + id);
        }

        try{
            repository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Erro de integridade referencial! Não é possível excluir uma pessoa que possui endereço ou contatos vinculados.");
        }
    }

    private void copyDtoToEntity(PessoaDTO dto, Pessoa entity) {
        entity.setNome(dto.getNome());
        entity.setEmail(dto.getEmail());
    }

}
