package com.poo.proyectomenunavas.config;

import com.poo.proyectomenunavas.entities.Despensa;
import com.poo.proyectomenunavas.entities.Gerente;
import com.poo.proyectomenunavas.entities.Ingrediente;
import com.poo.proyectomenunavas.repositories.DespensaRepository;
import com.poo.proyectomenunavas.repositories.GerenteRepository;
import com.poo.proyectomenunavas.repositories.IngredienteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HexFormat;

@Component
@Profile("dev")
public class DataLoader implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);
    private static final String DEMO_PASSWORD_SEED = "demo-gerente-local";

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
    public void run(String... args) {
        if (gerenteRepository.count() == 0) {
            Gerente gerente = new Gerente();
            gerente.setCedula("12345678");
            gerente.setNombre("Juan Pérez");
            gerente.setTelefono("261-456789");
            gerente.setCorreo("juan.perez@restaurant.com");
            gerente.setUsuario("juan");
            gerente.setContrasenia(hashDemoPassword(DEMO_PASSWORD_SEED));
            gerente = gerenteRepository.save(gerente);

            Despensa despensa = new Despensa();
            despensa.setGerente(gerente);
            despensa.setIngredientes(new ArrayList<>());
            despensa = despensaRepository.save(despensa);

            gerente.setDespensa(despensa);
            gerenteRepository.save(gerente);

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

            log.info("Datos iniciales de desarrollo cargados: Gerente '{}', Despensa (ID {}) y 3 ingredientes.",
                    gerente.getNombre(), despensa.getId());
        }
    }

    private String hashDemoPassword(String raw) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(raw.getBytes(StandardCharsets.UTF_8));
            return "{sha256}" + HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Algoritmo SHA-256 no disponible en la JVM", e);
        }
    }
}
