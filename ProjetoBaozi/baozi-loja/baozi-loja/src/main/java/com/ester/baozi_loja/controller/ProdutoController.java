package com.ester.baozi_loja.controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import com.ester.baozi_loja.service.ProdutoService;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.ester.baozi_loja.model.Produto;


@RestController
@RequestMapping("/produtos")
public class ProdutoController {

	private final ProdutoService produtoService;
	
	public ProdutoController(ProdutoService produtoService) {
	    this.produtoService = produtoService;
	
	}
	
	 @PostMapping
	    public Produto cadastrar(@RequestBody Produto produto) {
	        return produtoService.salvar(produto);
	    }

	
	 @GetMapping
	 public List<Produto> listarTodos() {
	     return produtoService.listarTodos();
	 }
	 
	 @GetMapping("/{id}")
	 public Optional<Produto> buscarPorId(@PathVariable Long id) {
	     return produtoService.buscarPorId(id);
	 }
	 
	 @DeleteMapping("/{id}")
	 public void excluir(@PathVariable Long id) {
	     produtoService.excluir(id);
	 }
	 
	 
	 //ATUALIZAÇÃO
	 @PutMapping("/{id}")
	 public Produto atualizar(@PathVariable Long id, @RequestBody Produto produto) {

	     produto.setId(id);

	     return produtoService.salvar(produto);
	 }
}
