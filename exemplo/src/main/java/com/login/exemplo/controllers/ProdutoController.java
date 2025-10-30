package com.login.exemplo.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login.exemplo.entity.Produto;
import com.login.exemplo.repositories.ProdutoRepository;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

	@Autowired
	ProdutoRepository produtoRepository;
	
	@PostMapping(value = "/cadastro")
	public ResponseEntity<Produto> SaveProd(@RequestBody Produto prod) {
		Produto produto = new Produto(prod.getName(), prod.getPreco(), prod.getQuantidade());
		produtoRepository.save(produto);
		return ResponseEntity.ok(produto);
	}
	
	@GetMapping(value = "produtos1")
	public ResponseEntity<?> listaDeProdutos() {
	    List<Produto> listaDeProdutos = produtoRepository.findAll();
	    return ResponseEntity.ok(listaDeProdutos);
	}
	
	@GetMapping(value = "produtos2")
	public List<Produto> listarProdutos() {
	    return produtoRepository.findAll(); //Faz a mesma coisa que o anterior, apenas é mais curto.
	}
	
	@GetMapping(value = "{id}")
	public ResponseEntity<?> produtoPorId(@PathVariable int id) {
		Optional<Produto> produto = produtoRepository.findById(id);
		if (produto.isPresent()) {
			return ResponseEntity.ok(produto);
	} else {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Produto não encontrado."); // 404
		}
	}
	
	@DeleteMapping(value = "/{id}")
	public ResponseEntity<?> deletar(@PathVariable int id) {
		if (produtoRepository.existsById(id)) {
			produtoRepository.deleteById(id);
			return ResponseEntity.status(HttpStatus.OK).body("Excluído com Sucesso!"); // 204
	} else {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Produto não encontrado."); // 404
		}
	}

	
	@PutMapping("/{id}")
	public ResponseEntity<?> atualizar(@PathVariable int id, @RequestBody Produto novoProduto) {
		Optional<Produto> ProdutoExistente = produtoRepository.findById(id);
		
		if (ProdutoExistente.isPresent()) {
			Produto Produto = ProdutoExistente.get();
			Produto.setName(novoProduto.getName());
			Produto.setPreco(novoProduto.getPreco());
			Produto.setQuantidade(novoProduto.getQuantidade());
			produtoRepository.save(Produto);
			return ResponseEntity.ok(Produto);
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Esse Produto não existe.");
		}
	}
}
