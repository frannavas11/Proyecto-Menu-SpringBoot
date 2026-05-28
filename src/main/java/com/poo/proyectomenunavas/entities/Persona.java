package com.poo.proyectomenunavas.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.hibernate.envers.Audited;

@Entity
@Table(name = "personas")
@Inheritance(strategy = InheritanceType.JOINED)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Persona extends Base {
    protected String cedula;
    protected String nombre;
    protected String telefono;
    protected String correo;
    protected String usuario = null;
    protected String contrasenia = null;
}
