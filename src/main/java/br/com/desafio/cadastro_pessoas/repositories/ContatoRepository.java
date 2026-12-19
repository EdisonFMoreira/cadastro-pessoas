package br.com.desafio.cadastro_pessoas.repositories;

import br.com.desafio.cadastro_pessoas.entities.Contato;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContatoRepository extends JpaRepository<Contato, Long> {
}
