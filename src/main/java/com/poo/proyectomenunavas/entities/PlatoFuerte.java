package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "plato_fuerte")
@NoArgsConstructor
@Getter
@Setter
public class PlatoFuerte extends Alimento {
}