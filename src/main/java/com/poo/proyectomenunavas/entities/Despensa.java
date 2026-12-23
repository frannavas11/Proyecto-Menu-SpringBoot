package com.poo.proyectomenunavas.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;

import java.util.List;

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
    @JsonIgnore
    private Gerente gerente;

    @OneToMany(mappedBy = "despensa", cascade = CascadeType.ALL)
    private List<Ingrediente> ingredientes;
}
