package edu.cecade.tareas.servicio;

import edu.cecade.tareas.modelo.*;
import edu.cecade.tareas.repositorio.RepositorioTareas;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ServicioTareas {

    private RepositorioTareas repo;
    private List<Estudiante> estudiantes = new ArrayList<>();
    private List<Docente> docentes = new ArrayList<>();

    public ServicioTareas(RepositorioTareas repo) {
        this.repo = repo;
    }

    public void registrarEstudiante(String nombre, String carnet, String grado) {
        estudiantes.add(new Estudiante(nombre, carnet, grado));
    }

    public void registrarDocente(String nombre, String codigo, String curso) {
        docentes.add(new Docente(nombre, codigo, curso));
    }

    private Estudiante buscarEstudiante(String carnet) {
        for (Estudiante e : estudiantes) {
            if (e.getCarnet().equals(carnet)) return e;
        }
        return null;
    }

    public void crearTarea(int id, String titulo, String desc, LocalDate fecha, String carnet) {
        Estudiante e = buscarEstudiante(carnet);
        if (e == null) throw new IllegalArgumentException("Estudiante no existe");
        repo.agregar(new Tarea(id, titulo, desc, fecha, e));
    }

    public void marcarEntregada(int id) {
        Tarea t = repo.buscarPorId(id);
        if (t == null) throw new IllegalArgumentException("Tarea no existe");
        t.marcarEntregada();
    }

    public List<Tarea> tareasPorEstudiante(String carnet) {
        return repo.buscarPorEstudiante(carnet);
    }

    public double porcentaje(String carnet) {
        List<Tarea> lista = repo.buscarPorEstudiante(carnet);
        if (lista.isEmpty()) return 0;
        int entregadas = 0;
        for (Tarea t : lista) {
            if (t.isEntregada()) entregadas++;
        }
        return (entregadas * 100.0) / lista.size();
    }
}