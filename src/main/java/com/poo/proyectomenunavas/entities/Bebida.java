package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "bebida")
@NoArgsConstructor
@Getter
@Setter
@Audited
public class Bebida extends Alimento {
}