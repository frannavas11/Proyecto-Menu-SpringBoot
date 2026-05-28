package com.poo.proyectomenunavas.services;

import com.poo.proyectomenunavas.entities.Gerente;
import com.poo.proyectomenunavas.repositories.BaseRepository;
import com.poo.proyectomenunavas.repositories.GerenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GerenteServiceImpl extends BaseServiceImpl<Gerente, Long> implements GerenteService {

    @Autowired
    private GerenteRepository repository;

    public GerenteServiceImpl(BaseRepository<Gerente, Long> baseRepository, GerenteRepository repository) {
        super(baseRepository);
        this.repository = repository;
    }
}
