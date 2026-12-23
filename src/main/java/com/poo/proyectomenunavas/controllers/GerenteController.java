package com.poo.proyectomenunavas.controllers;

import com.poo.proyectomenunavas.entities.Gerente;
import com.poo.proyectomenunavas.services.GerenteServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "${app.cors.allowed-origins:http://localhost:8080}")
@RequestMapping(path = "api/v1/gerentes")
public class GerenteController extends BaseControllerImpl<Gerente, GerenteServiceImpl, Long> {

    public GerenteController(GerenteServiceImpl servicio) {
        super(servicio);
    }
}
