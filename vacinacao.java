package com.atividade2.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class vacinacao {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int codigo;
	private String localAplicacao;
	private String status;
	
	public vacinacao () {
		
	}
	
	public vacinacao (int codigo, String localAplicacao, String status) {
		this.codigo = codigo;
		this.localAplicacao = localAplicacao;
		this.status = status;
	}

	public int getCodigo() {
		return codigo;
	}

	public String getLocalAplicacao() {
		return localAplicacao;
	}

	public String getStatus() {
		return status;
	}

}
