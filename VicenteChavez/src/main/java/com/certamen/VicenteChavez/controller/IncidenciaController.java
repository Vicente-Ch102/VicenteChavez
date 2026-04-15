package com.certamen.VicenteChavez.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.certamen.VicenteChavez.model.Incidencia;
import com.certamen.VicenteChavez.service.IncidenciaService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("api/v1/incidencias")
public class IncidenciaController {

    @Autowired
    private IncidenciaService incidenciaService;

    @GetMapping
    public ResponseEntity<?> getIncidencias() {
        List<Incidencia> lista = incidenciaService.readAll();
        if(lista.isEmpty()){
            return ResponseEntity.status(404).body("Recursos no encontrados");
        }
        return ResponseEntity.ok(lista);
    }

    @PostMapping
    public ResponseEntity<?> postIncidencia(@Valid @RequestBody Incidencia incidencia) {
        try {
            Incidencia i = incidenciaService.create(incidencia);
            return ResponseEntity.ok("Incidencia registrada!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error. Intente nuevamente" + e.getMessage());
        }
    }

    @PutMapping("modificar/{id}")
    public ResponseEntity<?> putIncidencia(@Valid @PathVariable int id, @RequestBody Incidencia incidencia) {
        try {
            incidenciaService.update(id, incidencia);
            return ResponseEntity.ok("Incidencia actualizada!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al actualizar." + e.getMessage());
        }        
    }

    @DeleteMapping("eliminar/{id}")
    public ResponseEntity<?> deleteIncidencia(@Valid @PathVariable int id){
        try {
            incidenciaService.delete(id);
            return ResponseEntity.ok("Incidencia eliminada!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al eliminar." + e.getMessage());
        }
    }

    @GetMapping("seed")
    public String getSeed() {
        incidenciaService.seed();
        return "Incidencias generadas!";
    }

    @GetMapping("obtenerporid/{id}")
    public ResponseEntity<?> getReadId(@Valid @PathVariable int id) {
        try {
            Incidencia i = incidenciaService.readById(id);
            return ResponseEntity.ok(i);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al obtener información." + e.getMessage());
        }
    }

    @GetMapping("obtener_por_usuario/{usuario}")
    public ResponseEntity<?> getByNombre(@Valid @PathVariable String usuario) {
        try {
            Incidencia i = incidenciaService.readByUsuario(usuario);
            return ResponseEntity.ok(i);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al obtener información." + e.getMessage());
        }
    }
    
    
    
    
    

}
