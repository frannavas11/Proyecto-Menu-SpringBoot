package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "bebida")
@NoArgsConstructor
@Getter
@Setter

public class Bebida extends Alimento {
}