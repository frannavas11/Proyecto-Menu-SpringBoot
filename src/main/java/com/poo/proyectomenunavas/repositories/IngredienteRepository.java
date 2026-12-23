package com.poo.proyectomenunavas.repositories;

import com.poo.proyectomenunavas.entities.Ingrediente;
import org.springframework.stereotype.Repository;

@Repository
public interface IngredienteRepository extends BaseRepository<Ingrediente, Long> {
    boolean existsByNombreIgnoreCase(String nombre);
    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Long id);
}
