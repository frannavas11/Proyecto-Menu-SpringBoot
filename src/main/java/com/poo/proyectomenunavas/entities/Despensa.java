package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "despensa")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class Despensa extends Base {

    @OneToOne
    @JoinColumn(name = "fk_gerente", referencedColumnName = "cedula")
    private Gerente gerente;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_despensa")
    private List<Ingrediente> ingredientes;
}