package com.ester.baozi_loja.service;
import com.ester.baozi_loja.model.Cliente;
import com.ester.baozi_loja.repository.ClienteRepository;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class ClienteService {
	private ClienteRepository clienteRepository;
	
	public ClienteService(ClienteRepository clienteRepository) {
	    this.clienteRepository = clienteRepository;
	}
	
	public Cliente salvar(Cliente cliente) {

	    return clienteRepository.save(cliente);

	}
	public List<Cliente> listarTodos() {
	    return clienteRepository.findAll();
	}
	
	public Optional<Cliente> buscarPorId(Long id) {
	    return clienteRepository.findById(id);
	}
	
	public void excluir(Long id) {
	    clienteRepository.deleteById(id);
	}
	
}

