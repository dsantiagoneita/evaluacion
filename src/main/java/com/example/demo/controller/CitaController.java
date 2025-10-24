package com.example.demo.controller;

import com.example.demo.model.Cita;
import com.example.demo.model.Usuario;
import com.example.demo.model.Servicio;
import com.example.demo.model.Profesional;
import com.example.demo.service.CitaService;
import com.example.demo.service.UsuarioService;
import com.example.demo.service.ServicioService;
import com.example.demo.service.ProfesionalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/citas")
public class CitaController {

	@Autowired
	private CitaService citaService;

	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private ServicioService servicioService;

	@Autowired
	private ProfesionalService profesionalService;

	@GetMapping("/listar")
	public String listarCitas(Model model) {
		List<Cita> citas = citaService.getAllCitas();
		model.addAttribute("citas", citas);
		model.addAttribute("titulo", "Lista de Citas");
		return "citas";
	}

	@GetMapping("/nuevo")
	public String mostrarFormularioNuevaCita(Model model) {
		model.addAttribute("cita", new Cita());
		model.addAttribute("usuarios", usuarioService.getAllUsuarios());
		model.addAttribute("servicios", servicioService.getAllServicios());
		model.addAttribute("profesionales", profesionalService.getAllProfesionales());
		model.addAttribute("titulo", "Nueva Cita");
		return "crear_cita";
	}

	@PostMapping("/guardar")
	public String guardarCita(@ModelAttribute Cita cita) {
		citaService.saveCita(cita);
		return "redirect:/citas/listar";
	}

	@GetMapping("/editar/{id}")
	public String mostrarFormularioEditarCita(@PathVariable Long id, Model model) {
		Cita cita = citaService.getCitaById(id)
				.orElseThrow(() -> new IllegalArgumentException("Cita no encontrada: " + id));
		model.addAttribute("cita", cita);
		model.addAttribute("usuarios", usuarioService.getAllUsuarios());
		model.addAttribute("servicios", servicioService.getAllServicios());
		model.addAttribute("profesionales", profesionalService.getAllProfesionales());
		model.addAttribute("titulo", "Editar Cita");
		return "editar_cita";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizarCita(@PathVariable Long id, @ModelAttribute Cita cita) {
		cita.setId(id);
		citaService.saveCita(cita);
		return "redirect:/citas/listar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminarCita(@PathVariable Long id) {
		citaService.deleteCita(id);
		return "redirect:/citas/listar";
	}

	@GetMapping("/cambiar-estado/{id}/{estado}")
	public String cambiarEstadoCita(@PathVariable Long id, @PathVariable String estado) {
		citaService.updateEstado(id, estado);
		return "redirect:/citas/listar";
	}
}