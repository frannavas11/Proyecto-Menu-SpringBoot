package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "adicionales")
@NoArgsConstructor
@Getter
@Setter
public class Adicionales extends Alimento {
}
