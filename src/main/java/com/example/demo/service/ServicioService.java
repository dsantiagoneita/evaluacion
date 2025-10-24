package com.example.demo.service;

import com.example.demo.model.Servicio;
import com.example.demo.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ServicioService {

	@Autowired
	private ServicioRepository servicioRepository;

	public List<Servicio> getAllServicios() {
		return servicioRepository.findAll();
	}

	public Optional<Servicio> getServicioById(Long id) {
		return servicioRepository.findById(id);
	}

	public Servicio saveServicio(Servicio servicio) {
		return servicioRepository.save(servicio);
	}

	public void deleteServicio(Long id) {
		servicioRepository.deleteById(id);
	}

	public List<Servicio> findByNombre(String nombre) {
		return servicioRepository.findByNombreContainingIgnoreCase(nombre);
	}

	public List<Servicio> findByPrecioRange(Double min, Double max) {
		return servicioRepository.findByPrecioBetween(min, max);
	}
}