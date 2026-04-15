package com.certamen.VicenteChavez.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.certamen.VicenteChavez.model.Incidencia;

@Repository
public class IncidenciaRepository {
    
    private List<Incidencia> incidencias = new ArrayList<>();

    private List<Incidencia> listaPorUsuario = new ArrayList<>();

    public Incidencia agregar(Incidencia incidencia){
        incidencias.add(incidencia);
        return incidencia;
    }

    public List<Incidencia> leerTodo(){
        return incidencias;
    }

    public Incidencia obtenerPorId(int id){
        for (Incidencia i : incidencias) {
            if(i.getId() == id){
                return i;
            }
        }
        return null;
    }

    public Incidencia modificar(int id, Incidencia incidencia){
        Incidencia i = obtenerPorId(id);
        if(i != null){
            i.setId(incidencia.getId());
            i.setDescripcionProblema(incidencia.getDescripcionProblema());
            i.setEstadoIncidencia(incidencia.getEstadoIncidencia());
            i.setNivelPrioridad(incidencia.getNivelPrioridad());
            i.setUsuario(incidencia.getUsuario());
            i.setFechaRegistro(incidencia.getFechaRegistro());
            return i;
        }
        return null;
    }

    public boolean eliminar(int id){
        Incidencia i = obtenerPorId(id);
        if(i != null){
            incidencias.remove(i);
            return true;
        }
        return false;
    }

    public void seed(){
        incidencias.add(new Incidencia("Problema muy grave", "En curso", "Alta", "Juanito", "13/04/2026"));
        incidencias.add(new Incidencia("Problema no tan grave", "Ingresado", "Baja", "Wacoldo", "12/04/2026"));
        incidencias.add(new Incidencia("Problema gravisimo", "Solucionado", "Alta", "Juanito JR", "01/04/2026"));
        incidencias.add(new Incidencia("Problemilla", "En curso", "Baja", "Juan", "07/04/2026"));
        incidencias.add(new Incidencia("Problema", "Ingresado", "Media", "Gualberto", "13/04/2026"));
    }

    public Incidencia obtenerPorUsuario(String usuario){
        for (Incidencia i : incidencias) {
            if(i.getUsuario().equalsIgnoreCase(usuario)){
                listaPorUsuario.add(i);
                return i;
            }
        }
        return null;
    }

}
