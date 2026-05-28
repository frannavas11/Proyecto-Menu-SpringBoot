package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.hibernate.envers.Audited;

@Entity
@Table(name = "ingredientes")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Ingrediente extends Base{

    @Column(name = "stock_kg", nullable = false)
    private int stock;

    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @ManyToOne
    @JoinColumn(name="id_despensa")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private Despensa despensa;
}
