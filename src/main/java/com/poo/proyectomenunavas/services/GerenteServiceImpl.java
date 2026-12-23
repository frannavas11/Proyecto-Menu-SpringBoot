package com.poo.proyectomenunavas.services;

import com.poo.proyectomenunavas.entities.Gerente;
import com.poo.proyectomenunavas.repositories.GerenteRepository;
import org.springframework.stereotype.Service;

@Service
public class GerenteServiceImpl extends BaseServiceImpl<Gerente, Long> implements GerenteService {

    public GerenteServiceImpl(GerenteRepository repository) {
        super(repository);
    }
}
