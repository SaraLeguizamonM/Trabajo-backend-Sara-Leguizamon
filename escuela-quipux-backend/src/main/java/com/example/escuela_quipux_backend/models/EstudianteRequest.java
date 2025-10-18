package com.example.escuela_quipux_backend.models;

import java.util.List;

public class EstudianteRequest {

    private Estudiante estudiante;
    private List<Curso> cursos;

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public void setEstudiante(Estudiante estudiante) {
        this.estudiante = estudiante;
    }

    public List<Curso> getCursos() {
        return cursos;
    }

    public void setCursos(List<Curso> cursos) {
        this.cursos = cursos;
    }
}
