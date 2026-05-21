package edu.cecade.tareas.repositorio;

import edu.cecade.tareas.modelo.Tarea;
import java.util.ArrayList;
import java.util.List;

public class RepositorioMemoriaTareas implements RepositorioTareas {

    private List<Tarea> tareas = new ArrayList<>();

    @Override
    public void agregar(Tarea tarea) {
        if (buscarPorId(tarea.getId()) != null) {
            throw new IllegalArgumentException("Ya existe una tarea con ese ID");
        }
        tareas.add(tarea);
    }

    @Override
    public Tarea buscarPorId(int id) {
        for (Tarea t : tareas) {
            if (t.getId() == id) return t;
        }
        return null;
    }

    @Override
    public List<Tarea> buscarPorEstudiante(String carnet) {
        List<Tarea> lista = new ArrayList<>();
        for (Tarea t : tareas) {
            if (t.getEstudiante().getCarnet().equals(carnet)) {
                lista.add(t);
            }
        }
        return lista;
    }
}