package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "mesero")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class Mesero extends Empleado {

    private double salario;
}