package br.com.desafio.cadastro_pessoas.services;


import br.com.desafio.cadastro_pessoas.dto.EnderecoDTO;
import br.com.desafio.cadastro_pessoas.entities.Endereco;
import br.com.desafio.cadastro_pessoas.entities.Pessoa;
import br.com.desafio.cadastro_pessoas.repositories.EnderecoRepository;
import br.com.desafio.cadastro_pessoas.repositories.PessoaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnderecoService {

    @Autowired
    private EnderecoRepository repository;

    @Autowired
    private PessoaRepository pessoaRepository;

    @Transactional(readOnly = true)
    public List<EnderecoDTO> findAll(){
        List<Endereco> list = repository.findAll();

        return list.stream().map(x -> new EnderecoDTO(x)).toList();
    }

    @Transactional(readOnly = true)
    public EnderecoDTO findById (Long id){
        Optional <Endereco> obj = repository.findById(id);

        Endereco entity = obj.orElseThrow(() ->  new RuntimeException("Endereço não encontrado! id: " + id));

        return new EnderecoDTO(entity);
    }

    @Transactional
    public EnderecoDTO insert(Long pessoaId, EnderecoDTO dto){
        // passo 1. puxar o id pessoa.
        Pessoa pessoa = pessoaRepository.findById(pessoaId)
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada! id: " + pessoaId));

        // passo 2. verificar se pessoa ja tem um endereço
        if (pessoa.getEndereco() != null) {
            throw new RuntimeException("Esta pessoa já possui um endereço cadastrado!");
        }

        Endereco entity = new Endereco();
        copyDtoToEntity(dto, entity);
        entity.setPessoa(pessoa);

        entity = repository.save(entity);
        return new EnderecoDTO(entity);
    }

    @Transactional
    public EnderecoDTO update(Long id, EnderecoDTO dto) {
        try {
            // 1. Pega o id do endereço
            Endereco entity = repository.getReferenceById(id);

            // 2. Copia o novo endereço
            copyDtoToEntity(dto, entity);

            // 3. Salva as alterações de endereço
            entity = repository.save(entity);
            return new EnderecoDTO(entity);
        } catch (EntityNotFoundException e) {
            // Se o passo 1 falhar porque o ID não existe no banco, cai aqui
            throw new RuntimeException("Endereço não encontrado! id: " + id);
        }
    }

    @Transactional
    public void delete(Long id) {
        // 1. Verifica se o endereço existe no banco; se não existir, lança exceção
        Endereco entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Endereço não encontrado! id: " + id));

        // 2. Solta o vínculo na memória do lado da Pessoa (o Pai continua existindo, só fica sem endereço)
        if (entity.getPessoa() != null) {
            entity.getPessoa().setEndereco(null);
        }

        // 3. Apaga o registro do endereço no PostgreSQL
        repository.delete(entity);
    }

    private void copyDtoToEntity(EnderecoDTO dto, Endereco entity) {
        entity.setCep(dto.getCep());
        entity.setRua(dto.getRua());
        entity.setNumero(dto.getNumero());
        entity.setCidade(dto.getCidade());
    }
}
