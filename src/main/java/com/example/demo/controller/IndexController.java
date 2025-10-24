package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class IndexController {

	@GetMapping({ "", "/", "/index" })
	public String mostrarIndex(Model model) {
		model.addAttribute("titulo", "Centro de Terapias - Inicio");
		return "index"; // Esto asume que index.html está en /templates/
	}

	@GetMapping("/dashboard")
	public String mostrarDashboard() {
		return "dashboard";
	}

	// Sugerencia: Agrega un mapping para el registro si no lo tienes
	@GetMapping("/register")
	public String mostrarRegistro(Model model) {
		model.addAttribute("titulo", "Registro de Cliente");
		// Aquí puedes agregar un objeto vacío para el form, ej:
		// model.addAttribute("usuario", new Usuario());
		return "register"; // Crea un nuevo archivo register.html para esto
	}
}