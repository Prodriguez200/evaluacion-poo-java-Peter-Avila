package edu.cecade.tareas.modelo;

import java.time.LocalDate;

public class Tarea {

    private int id;
    private String titulo;
    private String descripcion;
    private LocalDate fechaEntrega;
    private boolean entregada;
    private LocalDate fechaEntregada;
    private Estudiante estudiante;

    public Tarea(int id, String titulo, String descripcion, LocalDate fechaEntrega, Estudiante estudiante) {
        if (id <= 0) throw new IllegalArgumentException("ID inválido");
        if (titulo.isBlank() || descripcion.isBlank()) throw new IllegalArgumentException("Campos vacíos");
        if (estudiante == null) throw new IllegalArgumentException("Debe asignar un estudiante");

        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fechaEntrega = fechaEntrega;
        this.estudiante = estudiante;
        this.entregada = false;
    }

    public int getId() {
        return id;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public boolean isEntregada() {
        return entregada;
    }

    public void marcarEntregada() {
        this.entregada = true;
        this.fechaEntregada = LocalDate.now();
    }

    @Override
    public String toString() {
        return "Tarea " + id + " - " + titulo +
                " | Estudiante: " + estudiante.getNombre() +
                " | Entregada: " + (entregada ? "Sí" : "No");
    }
}