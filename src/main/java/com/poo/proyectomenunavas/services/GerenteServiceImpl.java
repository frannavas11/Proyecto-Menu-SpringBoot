package com.poo.proyectomenunavas.services;

import com.poo.proyectomenunavas.entities.Gerente;
import com.poo.proyectomenunavas.repositories.GerenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

@Service
public class GerenteServiceImpl implements GerenteService {

    @Autowired
    private GerenteRepository gerenteRepository;

    @Override
    @Transactional
    public Gerente findFirst() throws Exception {
        try {
            
            return gerenteRepository.findAll().get(0);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }

    @Override
    @Transactional
    public Gerente save(Gerente gerente) throws Exception {
        try {
            return gerenteRepository.save(gerente);
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
}