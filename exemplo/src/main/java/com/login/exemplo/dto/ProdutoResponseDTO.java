package com.login.exemplo.dto;

import com.login.exemplo.entity.Produto;

public class ProdutoResponseDTO {

	private String name;
	private double preco;
	private int quantidade;
	private double subTotal;
	
	
	public ProdutoResponseDTO(Produto prod) {
		this.name = prod.getName();
		this.preco = prod.getPreco();
		this.quantidade = prod.getQuantidade();
		this.subTotal = getSubTotal();
	}
	
	public String getName() {
		return name;
	}
	public double getPreco() {
		return preco;
	}
	public int getQuantidade() {
		return quantidade;
	}
	public double getSubTotal() {
		subTotal = preco * quantidade;
		return subTotal;
	}
}
