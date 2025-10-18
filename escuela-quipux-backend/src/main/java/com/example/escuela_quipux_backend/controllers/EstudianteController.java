package com.example.escuela_quipux_backend.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.escuela_quipux_backend.models.Estudiante;
import com.example.escuela_quipux_backend.models.EstudianteRequest;
import com.example.escuela_quipux_backend.services.EstudianteService;

@RestController
@RequestMapping("/estudiantes")
@CrossOrigin(origins = "http://localhost:4200")
public class EstudianteController {

    @Autowired
    private EstudianteService estudianteService;

    @GetMapping("/getEstudiante")
    public List<Estudiante> getAllEstudiantes() {
        return estudianteService.getAllEstudiantes();
    }

    @GetMapping("/nextCodigo")
    public String getNextCodigo() {
        return estudianteService.getNextCodigo();
    }

    @PostMapping("/postEstudiante")
    public Estudiante createEstudiante(@RequestBody EstudianteRequest request) {
        return estudianteService.createEstudiante(request);
    }
}
