package com.poo.proyectomenunavas.services;

import com.poo.proyectomenunavas.entities.Despensa;
import com.poo.proyectomenunavas.repositories.BaseRepository;
import com.poo.proyectomenunavas.repositories.DespensaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DespensaServiceImpl extends BaseServiceImpl<Despensa, Long> implements DespensaService {

    @Autowired
    private DespensaRepository repository;

    public DespensaServiceImpl(BaseRepository<Despensa, Long> baseRepository, DespensaRepository repository) {
        super(baseRepository);
        this.repository = repository;
    }
}
