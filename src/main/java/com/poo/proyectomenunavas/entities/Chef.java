package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "chef")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Chef extends Empleado {

    private double salario;
}