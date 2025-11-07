package com.login.exemplo.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProdutoRequestDTO {

	@NotNull(message = "O nome não pode ser nulo")
	private String name;
	
	@NotNull(message = "você ta fazendo merda")
	private double preco;
	
	@NotNull(message = "você está a fazer merda")
	private int quantidade;

	public ProdutoRequestDTO() {
		
	}

	public ProdutoRequestDTO(String name, double preco, int quantidade) {
		this.name = name;
		this.preco = preco;
		this.quantidade = quantidade;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}
}
