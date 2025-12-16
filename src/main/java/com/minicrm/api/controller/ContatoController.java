package com.minicrm.api.controller;

import com.minicrm.api.model.Cliente;
import com.minicrm.api.model.Contato;
import com.minicrm.api.repository.ClienteRepository;
import com.minicrm.api.repository.ContatoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contatos")
public class ContatoController {

    @Autowired
    private ContatoRepository contatoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @GetMapping
    public List<Contato> listar() {
        return contatoRepository.findAll();
    }

    // POST /contatos/{clienteId} -> Associa contato a um cliente específico
    @PostMapping("/{clienteId}")
    public ResponseEntity<Contato> adicionar(@PathVariable Long clienteId, @RequestBody Contato contato) {
        return clienteRepository.findById(clienteId)
                .map(cliente -> {
                    contato.setCliente(cliente);
                    Contato novoContato = contatoRepository.save(contato);
                    return ResponseEntity.status(HttpStatus.CREATED).body(novoContato);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        if (!contatoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        contatoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
