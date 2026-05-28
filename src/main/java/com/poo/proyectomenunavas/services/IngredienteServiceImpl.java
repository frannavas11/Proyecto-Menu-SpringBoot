package com.poo.proyectomenunavas.services;

import com.poo.proyectomenunavas.entities.Ingrediente;
import com.poo.proyectomenunavas.repositories.BaseRepository;
import com.poo.proyectomenunavas.repositories.IngredienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class IngredienteServiceImpl extends BaseServiceImpl <Ingrediente,Long> implements IngredienteService {
    @Autowired
    private IngredienteRepository ingredienteRepository;

    public IngredienteServiceImpl(BaseRepository<Ingrediente, Long> baseRepository, IngredienteRepository ingredienteRepository) {
        super(baseRepository);
        this.ingredienteRepository = ingredienteRepository;
    }
}
