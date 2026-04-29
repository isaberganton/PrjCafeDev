package com.example.demo.servicies;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.ClienteRequestDTO;
import com.example.demo.DTO.ClienteResponseDTO;
import com.example.demo.entities.Cliente;
import com.example.demo.entities.Pedido;
import com.example.demo.repositories.ClienteRepository;

@Service
public class ClienteService {

	private final ClienteRepository clienteRepository;

	@Autowired
	private ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}
	
	public ClienteResponseDTO getClienteById(Long id) {
		Cliente cliente = clienteRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
		return new ClienteResponseDTO (
				cliente.getIdCliente(),
				cliente.getNome(),
				cliente.getEmail()
		
				);
	}

	public Cliente getClienteByName(String nome) {
		return clienteRepository.findByNome(nome).orElse(null);
	}

	public List<ClienteResponseDTO> ListarClientes() {
		return clienteRepository.findAll().stream().map(cliente -> new ClienteResponseDTO(
				cliente.getIdCliente(),
				cliente.getNome(),
				cliente.getEmail()
				
				))
				.collect(Collectors.toList());
	}

	public ClienteResponseDTO save(ClienteRequestDTO dto) {
		if (dto.getEmail() == null || !dto.getEmail().contains("@")) {
			throw new RuntimeException("Seu Email está inválido");
		}
        Cliente cliente = new Cliente();
		cliente.setNome(dto.getNome());
		cliente.setEmail(dto.getEmail());
		

		Cliente salvo = clienteRepository.save(cliente);
		return new ClienteResponseDTO(
				salvo.getIdCliente(),
				salvo.getNome(),
				salvo.getEmail()
				);
	}

	public void deleteCliente(Long idCliente) {
		clienteRepository.deleteById(idCliente);
	}
	
	public Cliente atualizarClientePorId(Cliente clienteNovo, Long id) {

		Optional<Cliente> clienteOptional = clienteRepository.findById(id);



		if (clienteOptional.isPresent()) {

			Cliente cliente = clienteOptional.get();



			cliente.setNome(clienteNovo.getNome());

			cliente.setEmail(clienteNovo.getEmail());

			cliente.setIdCliente(clienteNovo.getIdCliente());
	

			return clienteRepository.save(cliente);

		} else {

			return null;

		}

	}
}
