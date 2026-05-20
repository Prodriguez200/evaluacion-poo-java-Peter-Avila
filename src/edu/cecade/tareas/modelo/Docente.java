package edu.cecade.tareas.modelo;

public class Docente extends Usuario {

    private String codigo;
    private String curso;

    public Docente(String nombre, String codigo, String curso) {
        super(nombre);
        if (codigo.isBlank() || curso.isBlank()) {
            throw new IllegalArgumentException("Código y curso no pueden estar vacíos");
        }
        this.codigo = codigo;
        this.curso = curso;
    }

    @Override
    public String mostrarInfo() {
        return "Docente: " + nombre + " - Código: " + codigo + " - Curso: " + curso;
    }
}