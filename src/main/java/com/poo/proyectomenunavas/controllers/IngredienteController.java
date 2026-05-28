package com.poo.proyectomenunavas.controllers;

import com.poo.proyectomenunavas.entities.Ingrediente;
import com.poo.proyectomenunavas.services.IngredienteServiceImpl;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "api/v1/ingredientes")
public class IngredienteController extends BaseControllerImpl<Ingrediente, IngredienteServiceImpl, Long> {
}
