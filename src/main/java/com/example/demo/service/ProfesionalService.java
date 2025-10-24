package com.example.demo.service;

import com.example.demo.model.Profesional;
import com.example.demo.repository.ProfesionalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProfesionalService {

	@Autowired
	private ProfesionalRepository profesionalRepository;

	public List<Profesional> getAllProfesionales() {
		return profesionalRepository.findAll();
	}

	public Optional<Profesional> getProfesionalById(Long id) {
		return profesionalRepository.findById(id);
	}

	public Profesional saveProfesional(Profesional profesional) {
		return profesionalRepository.save(profesional);
	}

	public void deleteProfesional(Long id) {
		profesionalRepository.deleteById(id);
	}

	public List<Profesional> findByEspecialidad(String especialidad) {
		return profesionalRepository.findByEspecialidadContainingIgnoreCase(especialidad);
	}

	public List<Profesional> findByUsuarioId(Long usuarioId) {
		return profesionalRepository.findByUsuarioId(usuarioId);
	}
}