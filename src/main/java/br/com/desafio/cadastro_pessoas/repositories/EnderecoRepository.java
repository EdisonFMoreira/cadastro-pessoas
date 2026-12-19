package br.com.desafio.cadastro_pessoas.repositories;

import br.com.desafio.cadastro_pessoas.entities.Endereco;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
}
