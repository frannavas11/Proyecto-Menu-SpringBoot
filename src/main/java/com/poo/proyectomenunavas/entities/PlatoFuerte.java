package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "plato_fuerte")
@NoArgsConstructor
@Getter
@Setter
@Audited
public class PlatoFuerte extends Alimento {
}