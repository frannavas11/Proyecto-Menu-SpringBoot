package com.poo.proyectomenunavas.controllers;

import com.poo.proyectomenunavas.entities.Gerente;
import com.poo.proyectomenunavas.services.GerenteServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "api/v1/gerentes")
public class GerenteController extends BaseControllerImpl<Gerente, GerenteServiceImpl, Long> {
}
