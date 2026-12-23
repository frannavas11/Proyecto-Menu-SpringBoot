package com.poo.proyectomenunavas.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.envers.Audited;

@Entity
@Table(name = "gerentes")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Audited
public class Gerente extends Persona {

    @OneToOne(mappedBy = "gerente", cascade = CascadeType.ALL)
    @JsonIgnore
    private Despensa despensa;
}
