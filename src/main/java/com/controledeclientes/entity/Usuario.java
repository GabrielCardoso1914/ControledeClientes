package com.controledeclientes.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Usuario")	
public class Usuario {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;

	@NotNull
	@NotBlank
	private String nome;

	@NotNull
	@NotBlank
	@Email(message = "Informe o e-mail corretamente")
	private String email;

	@NotNull
	@NotBlank
	private String telefone;

	@NotNull
	@NotBlank
	private String cidade;

	public void setId(Long id2) {
		// TODO Auto-generated method stub

	}
}
