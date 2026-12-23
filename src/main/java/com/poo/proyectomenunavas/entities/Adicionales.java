package com.poo.proyectomenunavas.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "adicionales")
@NoArgsConstructor
@Getter
@Setter
@Audited
public class Adicionales extends Alimento {
}
