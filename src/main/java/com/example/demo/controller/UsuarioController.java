package com.example.demo.controller;

import com.example.demo.model.Usuario;
import com.example.demo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

	@Autowired
	private UsuarioService usuarioService;

	@GetMapping("/listar")
	public String listarUsuarios(Model model) {
		List<Usuario> usuarios = usuarioService.getAllUsuarios();
		model.addAttribute("usuarios", usuarios);
		model.addAttribute("titulo", "Lista de Usuarios");
		return "usuarios";
	}

	@GetMapping("/nuevo")
	public String mostrarFormularioNuevoUsuario(Model model) {
		model.addAttribute("usuario", new Usuario());
		model.addAttribute("titulo", "Nuevo Usuario");
		return "crear_usuario";
	}

	@PostMapping("/guardar")
	public String guardarUsuario(@ModelAttribute Usuario usuario) {
		usuarioService.saveUsuario(usuario);
		return "redirect:/usuarios/listar";
	}

	@GetMapping("/editar/{id}")
	public String mostrarFormularioEditarUsuario(@PathVariable Long id, Model model) {
		Usuario usuario = usuarioService.getUsuarioById(id)
				.orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado: " + id));
		model.addAttribute("usuario", usuario);
		model.addAttribute("titulo", "Editar Usuario");
		return "editar_usuario";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizarUsuario(@PathVariable Long id, @ModelAttribute Usuario usuario) {
		usuario.setId(id);
		usuarioService.saveUsuario(usuario);
		return "redirect:/usuarios/listar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminarUsuario(@PathVariable Long id) {
		usuarioService.deleteUsuario(id);
		return "redirect:/usuarios/listar";
	}
}