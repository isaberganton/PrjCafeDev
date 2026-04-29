package com.example.demo.servicies;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.PedidoResponseDTO;
import com.example.demo.entities.Cliente;
import com.example.demo.entities.Pedido;
import com.example.demo.repositories.ClienteRepository;
import com.example.demo.repositories.PedidoRepository;

@Service
public class PedidoService {

	private final PedidoRepository pedidoRepository;
	
	@Autowired
	private ClienteRepository clienteRepository;

	@Autowired
	public PedidoService(PedidoRepository pedidoRepository) {
		this.pedidoRepository = pedidoRepository;
	}

	// LISTAR
	public List<PedidoResponseDTO> ListarPedidos() {
		return pedidoRepository.findAll().stream().map(pedido -> new PedidoResponseDTO(
				pedido.getIdPedido(),
				pedido.getDescricao(),
				pedido.getValorTotal(),
				pedido.getDataPedido()
				))
		.collect(Collectors.toList());
	}

	public PedidoResponseDTO buscarPorId(Long idPedido) {

		Pedido pedido = pedidoRepository.findById(idPedido)
			.orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

		return new PedidoResponseDTO(
			pedido.getIdPedido(),
			pedido.getDescricao(),
			pedido.getValorTotal(),
			pedido.getDataPedido()
		);
	}

	// SALVAR
	public Pedido save(Pedido pedido) {

	    if (pedido.getCliente() == null) {
	        throw new RuntimeException("Pedido precisa de cliente");
	    }

	    if (pedido.getValorTotal() <= 0) {
	        throw new RuntimeException("Valor inválido");
	    }

	    Long idCliente = pedido.getCliente().getIdCliente();

	    Cliente cliente = clienteRepository.findById(idCliente)
	        .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

	    pedido.setCliente(cliente);
	    return pedidoRepository.save(pedido);
	}

	// DELETAR
	public void deletePedido(Long idPedido) {
		pedidoRepository.deleteById(idPedido);
	}

	public Pedido atualizarPedidoPorId(Pedido pedidoNovo, Long idPedido) {

		Optional<Pedido> pedidoOptional = pedidoRepository.findById(idPedido);

		if (pedidoOptional.isPresent()) {

			Pedido pedido = pedidoOptional.get();

			pedido.setIdPedido(pedidoNovo.getIdPedido()); // (opcional remover)
			pedido.setDescricao(pedidoNovo.getDescricao());
			pedido.setDataPedido(pedidoNovo.getDataPedido());
			pedido.setValorTotal(pedidoNovo.getValorTotal());

			return pedidoRepository.save(pedido);

		} else {
			return null;
		}
	}
}