package br.com.desafio.cadastro_pessoas.controllers;

import br.com.desafio.cadastro_pessoas.dto.EnderecoDTO;
import br.com.desafio.cadastro_pessoas.services.EnderecoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
public class EnderecoController {

    @Autowired
    private EnderecoService service;

    @GetMapping(value = "/enderecos")
    public ResponseEntity<List<EnderecoDTO>> findAll(){
        List<EnderecoDTO> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/enderecos/{id}")
    public ResponseEntity<EnderecoDTO> findById (@PathVariable Long id){
        EnderecoDTO dto = service.findById(id);
        return ResponseEntity.ok().body(dto);
    }

    @PostMapping(value = "/pessoas/{pessoaId}/endereco")
    public ResponseEntity<EnderecoDTO> insert(@PathVariable Long pessoaId, @RequestBody EnderecoDTO dto) {
        dto = service.insert(pessoaId, dto);
        URI uri = ServletUriComponentsBuilder.fromCurrentContextPath().path("/enderecos/{id}")
                .buildAndExpand(dto.getId()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

    @PutMapping(value = "/enderecos/{id}")
    public ResponseEntity<EnderecoDTO> update (@PathVariable Long id, @RequestBody EnderecoDTO dto){
        dto = service.update(id, dto);
        return ResponseEntity.ok().body(dto);
    }

    @DeleteMapping(value = "/enderecos/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

}
