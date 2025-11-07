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

import com.login.exemplo.dto.ProdutoRequestDTO;
import com.login.exemplo.dto.ProdutoResponseDTO;
import com.login.exemplo.entity.Produto;
import com.login.exemplo.repositories.ProdutoRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("produto")
public class ProdutoController {

	@Autowired
	ProdutoRepository produtoRepository;
	
	@PostMapping(value = "/cadastro")
	public ResponseEntity<Produto> SaveProd(@Valid @RequestBody ProdutoRequestDTO prod) {
		Produto produto = new Produto(prod.getName(), prod.getPreco(), prod.getQuantidade());
		produtoRepository.save(produto);
		return ResponseEntity.ok(produto);
	}
	
	@GetMapping(value = "produtos1")
	public List<ProdutoResponseDTO> listarProdutos1() {
	    List<Produto> produtos = produtoRepository.findAll();
	    List<ProdutoResponseDTO> listaDeProdutos = produtos.stream().map(ProdutoResponseDTO::new).toList();
	    return listaDeProdutos;
	}
	
	@GetMapping(value = "{id}")
	public ResponseEntity<?> produtoPorId(@PathVariable int id) {
		Optional<Produto> produto = produtoRepository.findById(id);
		if (produto.isPresent()) {
			ProdutoResponseDTO prod = new ProdutoResponseDTO(produto.get());
			return ResponseEntity.ok(prod);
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
	public ResponseEntity<?> atualizar(@PathVariable int id, @Valid @RequestBody ProdutoRequestDTO atualizarProduto) {
		Optional<Produto> ProdutoExistente = produtoRepository.findById(id);
		
		if (ProdutoExistente.isPresent()) {
			Produto Produto = ProdutoExistente.get();
			Produto.setName(atualizarProduto.getName());
			Produto.setPreco(atualizarProduto.getPreco());
			Produto.setQuantidade(atualizarProduto.getQuantidade());
			produtoRepository.save(Produto);
			return ResponseEntity.ok(Produto);
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Esse Produto não existe.");
		}
	}
}
