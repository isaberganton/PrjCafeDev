package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.DTO.ClienteRequestDTO;
import com.example.demo.DTO.ClienteResponseDTO;
import com.example.demo.entities.Cliente;
import com.example.demo.servicies.ClienteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/clientes")
@CrossOrigin(origins = "*")
@Tag(name = "Clientes", description = "Gerenciamento de clientes da cafeteria")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping
    @Operation(summary = "Cadastrar cliente", description = "Cria um novo cliente no sistema")
    public ResponseEntity<ClienteResponseDTO> save(@RequestBody ClienteRequestDTO cliente) {
        ClienteResponseDTO novoCliente = clienteService.save(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoCliente);
    }

    @GetMapping
    @Operation(summary = "Listar todos", description = "Retorna uma lista de todos os clientes cadastrados")
    public ResponseEntity<List<ClienteResponseDTO>> listarClientes() {
        return ResponseEntity.ok(clienteService.ListarClientes());
    }

    @GetMapping("/buscar")
    @Operation(summary = "Buscar por nome", description = "Retorna um cliente específico baseado no nome informado")
    public ResponseEntity<Cliente> getClienteByName(@RequestParam String name) { 
        return ResponseEntity.ok(clienteService.getClienteByName(name));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar cliente", description = "Atualiza os dados de um cliente existente através do ID")
    public ResponseEntity<Cliente> atualizarClientePorId(
            @PathVariable Long id,
            @RequestBody Cliente cliente) {
        return ResponseEntity.ok(clienteService.atualizarClientePorId(cliente, id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar cliente", description = "Remove um cliente permanentemente do banco de dados")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        clienteService.deleteCliente(id);
        return ResponseEntity.noContent().build();
    }
}