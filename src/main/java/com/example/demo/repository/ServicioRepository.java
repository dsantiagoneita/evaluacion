package com.example.demo.repository;

import com.example.demo.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ServicioRepository extends JpaRepository<Servicio, Long> {
	List<Servicio> findByNombreContainingIgnoreCase(String nombre);

	List<Servicio> findByPrecioBetween(Double precioMin, Double precioMax);
}