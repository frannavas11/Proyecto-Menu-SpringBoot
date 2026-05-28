package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "postres")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class Postres extends Alimento {
}