package com.example.escuela_quipux_backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.escuela_quipux_backend.models.Curso;
import com.example.escuela_quipux_backend.models.CursoId;

@Repository
public interface CursoRepository extends JpaRepository<Curso, CursoId> {

}
