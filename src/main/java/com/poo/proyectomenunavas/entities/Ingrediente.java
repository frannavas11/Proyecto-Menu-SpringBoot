package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ingredientes")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Ingrediente extends Base{

    @Column(name = "stock_kg", nullable = false)
    private int stock;

    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @ManyToOne
    @JoinColumn(name="id_despensa")
    private Despensa despensa;
}
