package com.poo.proyectomenunavas.repositories;

import com.poo.proyectomenunavas.entities.Gerente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GerenteRepository extends JpaRepository<Gerente, String> {
}