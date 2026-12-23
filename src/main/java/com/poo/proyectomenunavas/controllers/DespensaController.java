package com.poo.proyectomenunavas.controllers;

import com.poo.proyectomenunavas.entities.Despensa;
import com.poo.proyectomenunavas.services.DespensaServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "${app.cors.allowed-origins:http://localhost:8080}")
@RequestMapping(path = "api/v1/despensas")
public class DespensaController extends BaseControllerImpl<Despensa, DespensaServiceImpl, Long> {

    public DespensaController(DespensaServiceImpl servicio) {
        super(servicio);
    }
}
