package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "postres")
@NoArgsConstructor
@Getter
@Setter
@Audited
public class Postres extends Alimento {
}