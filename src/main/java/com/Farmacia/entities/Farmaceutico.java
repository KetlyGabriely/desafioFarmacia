package com.Farmacia.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity

public class Farmaceutico {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotNull
	@NotBlank
	private String nome;
	
	@NotNull
	@NotBlank
	@Size (min = 20, max = 80, message = "O campo deve ter entre 20 e 80 caracteres")
	private String endereco;
	
	@NotNull
	@NotBlank
	@Size (min = 9, max = 9, message = "O campo deve ter 9 caracteres")
	private String telefone;
	
	@NotNull
	@NotBlank
	@Size (min = 11, max = 11, message = "O campo deve ter 11 caracteres")
	private String cpf;
	
	@Size (min = 7, max = 9, message = "O campo deve ter entre 7 e 9 caracteres")
	private String rg;
	
	@NotNull
	@NotEmpty
	private double salario;

	@NotNull
	@NotBlank
	@Size (min = 8, max = 9, message = "O campo deve ter entre 8 e 9 caracteres")
	private String crf;
	
	public Farmaceutico() {
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getRg() {
		return rg;
	}

	public void setRg(String rg) {
		this.rg = rg;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}

	public String getCrf() {
		return crf;
	}

	public void setCrf(String crf) {
		this.crf = crf;
	}

}
