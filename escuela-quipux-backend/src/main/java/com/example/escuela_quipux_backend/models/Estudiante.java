package com.example.escuela_quipux_backend.models;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "estudiantes")
public class Estudiante {

    @Id
    @NotBlank
    @Column(name = "codigo", nullable = false, unique = true, length = 20)
    private String codigo;

    @NotBlank
    @Column(name = "tipoDocumento", length = 5, nullable = false)
    private String tipoDocumento;

    @NotBlank
    @Column(name = "numeroDocumento", length = 20, nullable = false)
    private String numeroDocumento;

    @NotBlank
    @Column(name = "primerNombre", length = 50, nullable = false)
    private String primerNombre;

    @NotBlank
    @Column(name = "primerApellido", length = 50, nullable = false)
    private String primerApellido;

    @Column(name = "segundoApellido", length = 50)
    private String segundoApellido;

    @NotBlank
    @Column(name = "sexo", length = 10, nullable = false)
    private String sexo;

    @NotNull
    @Column(name = "fechaNacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    @Pattern(regexp = "\\d{10}")
    @Column(name = "celular", length = 15)
    private String celular;

    @NotBlank
    @Email
    @Column(name = "correoElectronico", unique = true, length = 100)
    private String correoElectronico;

    @Column(name = "direccionResidencia", length = 150)
    private String direccionResidencia;

    @Column(name = "ciudadResidencia", length = 50)
    private String ciudadResidencia;

    @Column(name = "grado", length = 5)
    private String grado;

    @Column(name = "grupo", length = 5)
    private String grupo;

    @NotBlank
    @Column(name = "estado", length = 20)
    private String estado;

    @OneToMany(mappedBy = "estudiante", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Curso> cursos;

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(String tipoDocumento) { this.tipoDocumento = tipoDocumento; }

    public String getNumeroDocumento() { return numeroDocumento; }
    public void setNumeroDocumento(String numeroDocumento) { this.numeroDocumento = numeroDocumento; }

    public String getPrimerNombre() { return primerNombre; }
    public void setPrimerNombre(String primerNombre) { this.primerNombre = primerNombre; }

    public String getPrimerApellido() { return primerApellido; }
    public void setPrimerApellido(String primerApellido) { this.primerApellido = primerApellido; }

    public String getSegundoApellido() { return segundoApellido; }
    public void setSegundoApellido(String segundoApellido) { this.segundoApellido = segundoApellido; }

    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getCelular() { return celular; }
    public void setCelular(String celular) { this.celular = celular; }

    public String getCorreoElectronico() { return correoElectronico; }
    public void setCorreoElectronico(String correoElectronico) { this.correoElectronico = correoElectronico; }

    public String getDireccionResidencia() { return direccionResidencia; }
    public void setDireccionResidencia(String direccionResidencia) { this.direccionResidencia = direccionResidencia; }

    public String getCiudadResidencia() { return ciudadResidencia; }
    public void setCiudadResidencia(String ciudadResidencia) { this.ciudadResidencia = ciudadResidencia; }

    public String getGrado() { return grado; }
    public void setGrado(String grado) { this.grado = grado; }

    public String getGrupo() { return grupo; }
    public void setGrupo(String grupo) { this.grupo = grupo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public List<Curso> getCursos() { return cursos; }
    public void setCursos(List<Curso> cursos) { this.cursos = cursos; }
}
