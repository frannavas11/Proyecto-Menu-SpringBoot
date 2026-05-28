package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "pedido")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Pedido extends Base {

    @ManyToOne
    @JoinColumn(name = "cedula_cliente")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "cedula_mesero")
    private Mesero mesero;

    @ManyToMany
    @JoinTable(
            name = "pedido_alimento",
            joinColumns = @JoinColumn(name = "id_pedido"),
            inverseJoinColumns = @JoinColumn(name = "id_alimento")
    )
    private List<Alimento> alimentos;

    private double precioTotalPedido;
    private boolean estado;
}