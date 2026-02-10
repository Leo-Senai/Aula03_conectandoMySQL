package com.ProjetoPetShop.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Chip {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String codigo;
	private String localColacao;
	private String status;

	public Chip() {

	}

	public Chip(long id, String codigo, String localColacao, String status) {
		this.id = id;
		this.codigo = codigo;
		this.localColacao = localColacao;
		this.status = status;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getLocalColacao() {
		return localColacao;
	}

	public void setLocalColacao(String localColacao) {
		this.localColacao = localColacao;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
