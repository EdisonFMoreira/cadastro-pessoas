package br.com.desafio.cadastro_pessoas.repositories;

import br.com.desafio.cadastro_pessoas.entities.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
}
