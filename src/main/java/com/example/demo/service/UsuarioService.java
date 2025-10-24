package com.example.demo.service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;

	public List<Usuario> getAllUsuarios() {
		return usuarioRepository.findAll();
	}

	public Optional<Usuario> getUsuarioById(Long id) {
		return usuarioRepository.findById(id);
	}

	public Usuario saveUsuario(Usuario usuario) {
		if (usuario.getFechaRegistro() == null) {
			usuario.setFechaRegistro(LocalDateTime.now());
		}
		return usuarioRepository.save(usuario);
	}

	public void deleteUsuario(Long id) {
		usuarioRepository.deleteById(id);
	}

	public Usuario findByEmail(String email) {
		return usuarioRepository.findByEmail(email);
	}

	public List<Usuario> findByNombre(String nombre) {
		return usuarioRepository.findByNombreContainingIgnoreCase(nombre);
	}

	public boolean existsByEmail(String email) {
		return usuarioRepository.findByEmail(email) != null;
	}
}