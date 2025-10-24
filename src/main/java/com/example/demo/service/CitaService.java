package com.example.demo.service;

import com.example.demo.model.Cita;
import com.example.demo.repository.CitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CitaService {

	@Autowired
	private CitaRepository citaRepository;

	public List<Cita> getAllCitas() {
		return citaRepository.findAll();
	}

	public Optional<Cita> getCitaById(Long id) {
		return citaRepository.findById(id);
	}

	public Cita saveCita(Cita cita) {
		if (cita.getEstado() == null || cita.getEstado().isEmpty()) {
			cita.setEstado("PENDIENTE");
		}
		return citaRepository.save(cita);
	}

	public void deleteCita(Long id) {
		citaRepository.deleteById(id);
	}

	public List<Cita> findByEstado(String estado) {
		return citaRepository.findByEstado(estado);
	}

	public List<Cita> findByFechaRange(LocalDateTime start, LocalDateTime end) {
		return citaRepository.findByFechaHoraBetween(start, end);
	}

	public List<Cita> findByUsuarioId(Long usuarioId) {
		return citaRepository.findByUsuarioId(usuarioId);
	}

	public List<Cita> findByProfesionalId(Long profesionalId) {
		return citaRepository.findByProfesionalId(profesionalId);
	}

	public Cita updateEstado(Long id, String estado) {
		Optional<Cita> citaOpt = citaRepository.findById(id);
		if (citaOpt.isPresent()) {
			Cita cita = citaOpt.get();
			cita.setEstado(estado);
			return citaRepository.save(cita);
		}
		return null;
	}
}