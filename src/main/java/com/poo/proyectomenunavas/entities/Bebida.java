package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "bebida")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class Bebida extends Alimento {
}