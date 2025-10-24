package com.example.demo.controller;

import com.example.demo.model.Servicio;
import com.example.demo.service.ServicioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/servicios")
public class ServicioController {

	@Autowired
	private ServicioService servicioService;

	@GetMapping("/listar")
	public String listarServicios(Model model) {
		List<Servicio> servicios = servicioService.getAllServicios();
		model.addAttribute("servicios", servicios);
		model.addAttribute("titulo", "Lista de Servicios");
		return "servicios";
	}

	@GetMapping("/nuevo")
	public String mostrarFormularioNuevoServicio(Model model) {
		model.addAttribute("servicio", new Servicio());
		model.addAttribute("titulo", "Nuevo Servicio");
		return "crear_servicio";
	}

	@PostMapping("/guardar")
	public String guardarServicio(@ModelAttribute Servicio servicio) {
		servicioService.saveServicio(servicio);
		return "redirect:/servicios/listar";
	}

	@GetMapping("/editar/{id}")
	public String mostrarFormularioEditarServicio(@PathVariable Long id, Model model) {
		Servicio servicio = servicioService.getServicioById(id)
				.orElseThrow(() -> new IllegalArgumentException("Servicio no encontrado: " + id));
		model.addAttribute("servicio", servicio);
		model.addAttribute("titulo", "Editar Servicio");
		return "editar_servicio";
	}

	@PostMapping("/actualizar/{id}")
	public String actualizarServicio(@PathVariable Long id, @ModelAttribute Servicio servicio) {
		servicio.setId(id);
		servicioService.saveServicio(servicio);
		return "redirect:/servicios/listar";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminarServicio(@PathVariable Long id) {
		servicioService.deleteServicio(id);
		return "redirect:/servicios/listar";
	}
}