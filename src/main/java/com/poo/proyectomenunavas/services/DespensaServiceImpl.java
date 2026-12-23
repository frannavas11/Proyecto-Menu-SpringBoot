package com.poo.proyectomenunavas.services;

import com.poo.proyectomenunavas.entities.Despensa;
import com.poo.proyectomenunavas.repositories.DespensaRepository;
import org.springframework.stereotype.Service;

@Service
public class DespensaServiceImpl extends BaseServiceImpl<Despensa, Long> implements DespensaService {

    public DespensaServiceImpl(DespensaRepository repository) {
        super(repository);
    }
}
