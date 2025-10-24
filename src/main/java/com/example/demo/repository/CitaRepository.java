package com.example.demo.repository;

import com.example.demo.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {
	List<Cita> findByEstado(String estado);

	List<Cita> findByFechaHoraBetween(LocalDateTime start, LocalDateTime end);

	List<Cita> findByUsuarioId(Long usuarioId);

	List<Cita> findByProfesionalId(Long profesionalId);
}