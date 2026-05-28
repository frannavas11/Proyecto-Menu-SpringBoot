package com.poo.proyectomenunavas.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "gerentes")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Gerente extends Persona{
    @OneToOne(mappedBy = "gerente", cascade = CascadeType.ALL)
    private Despensa despensa;
}
