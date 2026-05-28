package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "adicionales")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class Adicionales extends Alimento {
}