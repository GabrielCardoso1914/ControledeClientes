package com.controledeclientes.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.controledeclientes.entity.Usuario;
import com.controledeclientes.repository.usuarioRepository;

@Service
public class UsuarioService {

	private final usuarioRepository usuarioRepository;

	public UsuarioService(usuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}

	public List<Usuario> buscaTodosUsuarios() {
		return usuarioRepository.findAll();
	}

	public Usuario buscaUsuarioId(Long id) {
		Optional<Usuario> Usuario = usuarioRepository.findById(id);
		return Usuario.orElse(null);
	}

	public Usuario salvaUsuario(Usuario Usuario) {
		return usuarioRepository.save(Usuario);
	}

	public Usuario alterarUsuario(Long id, Usuario alterarU) {
		Optional<Usuario> existeUsuario = usuarioRepository.findById(id);
		if (existeUsuario.isPresent()) {
			Usuario usuario = existeUsuario.get();
			BeanUtils.copyProperties(alterarU, usuario, "id");
			return usuarioRepository.save(alterarU);
		}
		return null;
	}

	public boolean apagarUsuario(Long id) {
		Optional<Usuario> existeUsuario = usuarioRepository.findById(id);
		if (existeUsuario.isPresent()) {
			usuarioRepository.deleteById(id);
			return true;
		}
		return false;
	}
}
