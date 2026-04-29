package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.DTO.PedidoResponseDTO;
import com.example.demo.entities.Pedido;
import com.example.demo.servicies.PedidoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/pedidos")
@CrossOrigin(origins = "*") // Adicionado para evitar erros de CORS no Front-end/Swagger
@Tag(name = "Pedidos", description = "Gerenciamento de pedidos da cafeteria")
public class PedidoController {

	@Autowired
	private PedidoService pedidoService;

	@PostMapping
	@Operation(summary = "Criar pedido", description = "Registra um novo pedido no sistema")
	public ResponseEntity<Pedido> savePedido(@RequestBody Pedido pedido) {
		Pedido novoPedido = pedidoService.save(pedido);
		return ResponseEntity.status(HttpStatus.CREATED).body(novoPedido);
	}

	@GetMapping
	@Operation(summary = "Listar todos os pedidos", description = "Retorna uma lista de todos os pedidos realizados")
	public ResponseEntity<List<PedidoResponseDTO>> listarPedidos() {
		return ResponseEntity.ok(pedidoService.ListarPedidos());
	}

	@GetMapping("/{idPedido}")
	@Operation(summary = "Buscar pedido por ID", description = "Retorna os detalhes de um pedido específico")
	public ResponseEntity<PedidoResponseDTO> buscarPedidoPorId(@PathVariable Long idPedido) {
		return ResponseEntity.ok(pedidoService.buscarPorId(idPedido));
	}

	@PutMapping("/{idPedido}")
	@Operation(summary = "Atualizar pedido", description = "Atualiza os dados de um pedido existente")
	public ResponseEntity<Pedido> atualizarPedidoPorId(
			@PathVariable Long idPedido,
			@RequestBody Pedido pedido) {

		Pedido atualizado = pedidoService.atualizarPedidoPorId(pedido, idPedido);

		if (atualizado == null) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(atualizado);
	}

	@DeleteMapping("/{idPedido}")
	@Operation(summary = "Remover pedido", description = "Exclui um pedido do sistema através do ID")
	public ResponseEntity<Void> deletar(@PathVariable Long idPedido) {
		pedidoService.deletePedido(idPedido);
		return ResponseEntity.noContent().build();
	}
}