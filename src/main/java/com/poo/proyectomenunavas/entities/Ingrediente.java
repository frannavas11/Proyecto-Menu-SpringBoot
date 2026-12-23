package com.poo.proyectomenunavas.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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
public class Ingrediente extends Base {

    @Min(value = 0, message = "El stock no puede ser negativo.")
    @Column(name = "stock_kg", nullable = false)
    private int stock;

    @NotBlank(message = "El nombre del ingrediente es obligatorio.")
    @Size(max = 100, message = "El nombre no puede superar los 100 caracteres.")
    @Pattern(regexp = "^(?!\\s*\\d+\\s*$).+$", message = "El nombre del ingrediente no puede contener únicamente números.")
    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    @ManyToOne
    @JoinColumn(name = "id_despensa")
    @JsonIgnore
    private Despensa despensa;
}
