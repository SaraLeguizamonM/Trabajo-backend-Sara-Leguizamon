package com.example.escuela_quipux_backend.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.escuela_quipux_backend.models.Curso;
import com.example.escuela_quipux_backend.models.CursoId;
import com.example.escuela_quipux_backend.models.Estudiante;
import com.example.escuela_quipux_backend.models.EstudianteRequest;
import com.example.escuela_quipux_backend.repositories.CursoRepository;
import com.example.escuela_quipux_backend.repositories.EstudianteRepository;

import jakarta.transaction.Transactional;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private CursoRepository cursoRepository;

    public List<Estudiante> getAllEstudiantes() {
        return estudianteRepository.findAll();
    }

    public String getNextCodigo() {
        Estudiante lastEstudiante = estudianteRepository.findTopByOrderByCodigoDesc();
        if (lastEstudiante == null || lastEstudiante.getCodigo() == null) {
            return "2022001";
        }
        try {
            long lastNum = Long.parseLong(lastEstudiante.getCodigo());
            return String.valueOf(lastNum + 1);
        } catch (Exception e) {
            return "1";
        }
    }

    @Transactional
    public Estudiante createEstudiante(EstudianteRequest request) {
        Estudiante estudiante = request.getEstudiante();
        List<Curso> cursos = request.getCursos();

        Estudiante savedEstudiante = estudianteRepository.save(estudiante);

        if (cursos != null && !cursos.isEmpty()) {
            for (Curso curso : cursos) {
                CursoId cursoId = new CursoId();
                cursoId.setCodigoEst(savedEstudiante.getCodigo());
                // if incoming curso.id != null, try to copy codigoCurso; otherwise leave null
                if (curso.getId() != null && curso.getId().getCodigoCurso() != null) {
                    cursoId.setCodigoCurso(curso.getId().getCodigoCurso());
                }
                curso.setId(cursoId);
                curso.setEstudiante(savedEstudiante);
                cursoRepository.save(curso);
            }
        }

        return savedEstudiante;
    }
}
