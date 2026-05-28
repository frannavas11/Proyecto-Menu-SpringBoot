package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

import org.hibernate.envers.Audited;

@Entity
@Table(name = "despensa")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Despensa extends Base {

    @OneToOne
    @JoinColumn(name = "fk_gerente")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private Gerente gerente;

    @OneToMany(mappedBy = "despensa", cascade = CascadeType.ALL)
    private List<Ingrediente> ingredientes;
}