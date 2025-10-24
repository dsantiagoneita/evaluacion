package com.example.demo.controller;

import com.example.demo.model.Profesional;
import com.example.demo.model.Usuario;
import com.example.demo.service.ProfesionalService;
import com.example.demo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/profesionales")
public class ProfesionalController {

	@Autowired
	private ProfesionalService profesionalService;

	@Autowired
	private UsuarioService usuarioService;

	@GetMapping("/listar")
	public String listarProfesionales(Model model) {
		List<Profesional> profesionales = profesionalService.getAllProfesionales();
		model.addAttribute("profesionales", profesionales);
		model.addAttribute("titulo", "Lista de Profesionales");
		return "profesionales";
	}

	@GetMapping("/nuevo")
	public String mostrarFormularioNuevoProfesional(Model model) {
		model.addAttribute("profesional", new Profesional());
		model.addAttribute("usuarios", usuarioService.getAllUsuarios());
		model.addAttribute("titulo", "Nuevo Profesional");
		return "crear_profesional";
	}

	@PostMapping("/guardar")
	public String guardarProfesional(@ModelAttribute Profesional profesional) {
		profesionalService.saveProfesional(profesional);
		return "redirect:/profesionales/listar";
	}

	@GetMapping("/editar/{id}")
	public String mostrarFormularioEditarProfesional(@PathVariable Long id, Model model) {
		Profesional profesional = profesionalService.getProfesionalById(id)
				.orElseThrow(() -> new IllegalArgumentException("Profesional no encontrado: " + id));
		model.addAttribute("profesional", profesional);
		model.addAttribute("usuarios", usuarioService.getAllUsuarios());
		model.addAttribute("titulo", "Editar Profesional");
		return "editar_profesional";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizarProfesional(@PathVariable Long id, @ModelAttribute Profesional profesional) {
		profesional.setId(id);
		profesionalService.saveProfesional(profesional);
		return "redirect:/profesionales/listar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminarProfesional(@PathVariable Long id) {
		profesionalService.deleteProfesional(id);
		return "redirect:/profesionales/listar";
	}
}