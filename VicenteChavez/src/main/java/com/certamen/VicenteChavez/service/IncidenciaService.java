package com.certamen.VicenteChavez.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.certamen.VicenteChavez.model.Incidencia;
import com.certamen.VicenteChavez.repository.IncidenciaRepository;

@Service
public class IncidenciaService {

    @Autowired
    private IncidenciaRepository incidenciaRepository;

    public Incidencia create(Incidencia incidencia){
        return incidenciaRepository.agregar(incidencia);
    }

    public List<Incidencia> readAll(){
        return incidenciaRepository.leerTodo();
    }

    public Incidencia readById(int id){
        return incidenciaRepository.obtenerPorId(id);
    }

    public Incidencia update(int id, Incidencia incidencia){
        return incidenciaRepository.modificar(id, incidencia);
    }

    public boolean delete(int id){
        return incidenciaRepository.eliminar(id);
    }

    public void seed(){
        incidenciaRepository.seed();
    }

    public Incidencia readByUsuario(String usuario){
        return incidenciaRepository.obtenerPorUsuario(usuario);
    }

}
