package com.ester.baozi_loja.service;
import com.ester.baozi_loja.repository.ProdutoRepository;
import com.ester.baozi_loja.model.Produto;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class ProdutoService {
	private ProdutoRepository produtoRepository;
	
	public ProdutoService(ProdutoRepository produtoRepository) {
	    this.produtoRepository = produtoRepository;
	}
	
	public Produto salvar(Produto produto) {

	    return produtoRepository.save(produto);

	}
	public List<Produto> listarTodos() {
	    return produtoRepository.findAll();
	}
	
	public Optional<Produto> buscarPorId(Long id) {
	    return produtoRepository.findById(id);
	}
	
	public void excluir(Long id) {
	    produtoRepository.deleteById(id);
	}
	
}


