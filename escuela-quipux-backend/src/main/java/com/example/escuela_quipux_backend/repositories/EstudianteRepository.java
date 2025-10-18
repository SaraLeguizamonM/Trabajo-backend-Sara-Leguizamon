package com.example.escuela_quipux_backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.escuela_quipux_backend.models.Estudiante;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
	Estudiante findTopByOrderByCodigoDesc();
}
