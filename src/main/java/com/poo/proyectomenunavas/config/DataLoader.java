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
            gerente.setCedula("12345678");
            gerente.setNombre("Juan Pérez");
            gerente.setTelefono("261-456789");
            gerente.setCorreo("juan.perez@restaurant.com");
            gerente.setUsuario("juan");
            gerente.setContrasenia("1234");
            gerente = gerenteRepository.save(gerente);

            Despensa despensa = new Despensa();
            despensa.setGerente(gerente);
            despensa.setIngredientes(new ArrayList<>());
            despensa = despensaRepository.save(despensa);

            gerente.setDespensa(despensa);
            gerenteRepository.save(gerente);

            // Agregar ingredientes iniciales
            Ingrediente sal = new Ingrediente();
            sal.setNombre("Sal");
            sal.setStock(10);
            sal.setDespensa(despensa);
            ingredienteRepository.save(sal);

            Ingrediente pimienta = new Ingrediente();
            pimienta.setNombre("Pimienta");
            pimienta.setStock(5);
            pimienta.setDespensa(despensa);
            ingredienteRepository.save(pimienta);

            Ingrediente aceite = new Ingrediente();
            aceite.setNombre("Aceite de Oliva");
            aceite.setStock(8);
            aceite.setDespensa(despensa);
            ingredienteRepository.save(aceite);

            System.out.println("Datos iniciales cargados con éxito: Gerente 'Juan Pérez', Despensa (ID 1) y 3 Ingredientes.");
        }
    }
}
