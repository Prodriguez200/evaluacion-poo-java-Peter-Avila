package edu.cecade.tareas.repositorio;

import edu.cecade.tareas.modelo.Tarea;
import java.util.List;

public interface RepositorioTareas {
    void agregar(Tarea tarea);
    Tarea buscarPorId(int id);
    List<Tarea> buscarPorEstudiante(String carnet);
}