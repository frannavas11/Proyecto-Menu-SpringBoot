package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;
import java.util.List;

@Entity
@Table(name = "receta")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Receta extends Base {

    private String nombreReceta;
    private String descripcionProceso;

    @ManyToOne
    @JoinColumn(name = "cedula_chef")
    private Chef chef;

    @ManyToMany
    @JoinTable(
            name = "receta_ingrediente",
            joinColumns = @JoinColumn(name = "id_receta"),
            inverseJoinColumns = @JoinColumn(name = "id_ingrediente")
    )
    private List<Ingrediente> ingredientes;
}