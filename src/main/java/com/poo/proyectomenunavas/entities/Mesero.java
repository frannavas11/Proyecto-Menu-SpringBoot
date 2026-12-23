package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "mesero")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Mesero extends Empleado {

    private double salario;
}