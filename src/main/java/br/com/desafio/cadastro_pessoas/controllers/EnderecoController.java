package br.com.desafio.cadastro_pessoas.controllers;

import br.com.desafio.cadastro_pessoas.dto.EnderecoDTO;
import br.com.desafio.cadastro_pessoas.services.EnderecoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/enderecos")
public class EnderecoController {

    @Autowired
    private EnderecoService service;

    @GetMapping
    public ResponseEntity<List<EnderecoDTO>> findAll(){
        List<EnderecoDTO> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    public ResponseEntity<EnderecoDTO> findById (@PathVariable Long id){
        EnderecoDTO dto = service.findById(id);
        return ResponseEntity.ok().body(dto);

    }

}
