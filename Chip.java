package com.atividade2.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Chip {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long codigo;
	private String locColocacao;
	private String status;
	public Chip() {
	}
	public Chip(long codigo, String locColocacao, String status) {
	this.codigo = codigo;
	this.locColocacao = locColocacao;
	this.status = status;
	}

	public long getCodigo() {
	return codigo;
	}

	public String getLocColocacao() {
	return locColocacao;
	}

	public String getStatus() {
	return status;
	}
	
}
