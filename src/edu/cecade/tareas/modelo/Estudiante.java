package edu.cecade.tareas.modelo;

public class Estudiante extends Usuario {

    private String carnet;
    private String grado;

    public Estudiante(String nombre, String carnet, String grado) {
        super(nombre);
        if (carnet.isBlank() || grado.isBlank()) {
            throw new IllegalArgumentException("Carnet y grado no pueden estar vacíos");
        }
        this.carnet = carnet;
        this.grado = grado;
    }

    public String getCarnet() {
        return carnet;
    }

    @Override
    public String mostrarInfo() {
        return "Estudiante: " + nombre + " - Carnet: " + carnet + " - Grado: " + grado;
    }
}