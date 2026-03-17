package com.controledeclientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.controledeclientes.entity.Usuario;

public interface usuarioRepository extends JpaRepository<Usuario, Long> {
}
