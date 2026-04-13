package com.certamen.VicenteChavez.model;

import java.util.concurrent.atomic.AtomicInteger;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Incidencia {

    private static final AtomicInteger contador = new AtomicInteger(1);

    private int id;

    @NotBlank(message = "Debe haber una descripcion del problema")
    @Size(min= 5, max= 20, message = "La descripcion debe tener entre 5 a 20 caracteres")
    private String descripcionProblema;

    @NotBlank(message = "Debe haber un estado")
    @Size(min= 5, max= 20, message = "El estado debe tener entre 5 a 20 caracteres")
    private String estadoIncidencia;

    @NotBlank(message = "Debe existir un nivel de prioridad")
    @Size(min= 4, max= 15, message = "El nivel de prioridad debe tener entre 5 a 20 caracteres")
    private String nivelPrioridad;

    @NotBlank(message = "Debe haber un usuario")
    @Size(min= 3, max= 20, message = "El usuario debe tener entre 3 a 20 caracteres")
    private String usuario;

    @NotBlank(message = "Debe existir una fecha de registro")
    @Size(min= 10, max= 20, message = "La fecha debe tener debe tener entre 10 a 20 caracteres")
    private String fechaRegistro;

    public Incidencia(String descripcionProblema, String estadoIncidencia, String nivelPrioridad, String usuario, String fechaRegistro){
        this.id = contador.getAndIncrement();
        this.descripcionProblema = descripcionProblema;
        this.estadoIncidencia = estadoIncidencia;
        this.nivelPrioridad = nivelPrioridad;
        this.usuario = usuario;
        this.fechaRegistro = fechaRegistro;
    }

}
