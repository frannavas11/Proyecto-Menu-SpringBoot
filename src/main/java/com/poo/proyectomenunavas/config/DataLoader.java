package com.poo.proyectomenunavas.config;

import com.poo.proyectomenunavas.entities.Despensa;
import com.poo.proyectomenunavas.entities.Gerente;
import com.poo.proyectomenunavas.entities.Ingrediente;
import com.poo.proyectomenunavas.repositories.DespensaRepository;
import com.poo.proyectomenunavas.repositories.GerenteRepository;
import com.poo.proyectomenunavas.repositories.IngredienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
public class DataLoader implements CommandLineRunner {

    private final GerenteRepository gerenteRepository;
    private final DespensaRepository despensaRepository;
    private final IngredienteRepository ingredienteRepository;

    public DataLoader(GerenteRepository gerenteRepository,
                      DespensaRepository despensaRepository,
                      IngredienteRepository ingredienteRepository) {
        this.gerenteRepository = gerenteRepository;
        this.despensaRepository = despensaRepository;
        this.ingredienteRepository = ingredienteRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Cargar Gerente por defecto si no existe ninguno
        if (gerenteRepository.count() == 0) {
            Gerente gerente = new Gerente();
            gerente.setCedula("4242356");
            gerente.setNombre("Francisco Navas");
            gerente.setTelefono("2622-662044");
            gerente.setCorreo("francisnll1911@uncuyo.com");
            gerente.setUsuario("francisco");
            gerente.setContrasenia("4686");
            gerente = gerenteRepository.save(gerente);

            Despensa despensa = new Despensa();
            despensa.setGerente(gerente);
            despensa.setIngredientes(new ArrayList<>());
            despensa = despensaRepository.save(despensa);

            gerente.setDespensa(despensa);
            gerenteRepository.save(gerente);

            // Agregar ingredientes iniciales
            Ingrediente Tomate = new Ingrediente();
            Tomate.setNombre("Tomate");
            Tomate.setStock(10);
            Tomate.setDespensa(despensa);
            ingredienteRepository.save(Tomate);

            Ingrediente Carne = new Ingrediente();
            Carne.setNombre("Carne");
            Carne.setStock(5);
            Carne.setDespensa(despensa);
            ingredienteRepository.save(Carne);

            Ingrediente cuis = new Ingrediente();
            cuis.setNombre("Carne de cuis");
            cuis.setStock(8);
            cuis.setDespensa(despensa);
            ingredienteRepository.save(cuis);

            System.out.println("Datos iniciales cargados con éxito: Gerente 'Francisco Navas', Despensa (ID 1) y 3 Ingredientes.");
        }
    }
}
