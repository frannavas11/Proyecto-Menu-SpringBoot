package com.poo.proyectomenunavas.services;

import com.poo.proyectomenunavas.entities.Gerente;

public interface GerenteService {
    Gerente findFirst() throws Exception;
    Gerente save(Gerente gerente) throws Exception;
}