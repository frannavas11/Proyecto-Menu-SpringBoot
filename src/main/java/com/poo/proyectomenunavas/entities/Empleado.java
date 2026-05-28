package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "empleado")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class Empleado extends Persona {

    private String fechaVinculacion;
    private String horaIngreso;
    private String horaSalida;
}