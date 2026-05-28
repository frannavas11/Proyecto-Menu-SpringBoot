package com.poo.proyectomenunavas.repositories;

import com.poo.proyectomenunavas.entities.Cliente;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends BaseRepository<Cliente, Long> {
}
