package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "chef")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class Chef extends Empleado {

    private double salario;
}