package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "menu")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Menu extends Base {

    @ManyToOne
    @JoinColumn(name = "cedula_gerente")
    private Gerente gerente;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "id_menu")
    private List<Alimento> alimentos;
}