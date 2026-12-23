package com.poo.proyectomenunavas;

import com.poo.proyectomenunavas.entities.Ingrediente;
import com.poo.proyectomenunavas.repositories.IngredienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
class IngredienteControllerIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private IngredienteRepository ingredienteRepository;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
    }

    @Test
    void crearIngredienteValido_retorna201YPersiste() throws Exception {
        String payload = """
                {
                  "nombre": "Harina 0000",
                  "stock": 12
                }
                """;

        mockMvc.perform(post("/api/v1/ingredientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.nombre", is("Harina 0000")))
                .andExpect(jsonPath("$.stock", is(12)));

        assertThat(ingredienteRepository.existsByNombreIgnoreCase("Harina 0000")).isTrue();
    }

    @Test
    void crearIngredienteConDatosInvalidos_retorna400() throws Exception {
        String stockNegativo = """
                {
                  "nombre": "Azúcar",
                  "stock": -5
                }
                """;

        mockMvc.perform(post("/api/v1/ingredientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(stockNegativo))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details.stock", notNullValue()));

        String nombreSoloNumeros = """
                {
                  "nombre": "12345",
                  "stock": 10
                }
                """;

        mockMvc.perform(post("/api/v1/ingredientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(nombreSoloNumeros))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.details.nombre", notNullValue()));
    }

    @Test
    void actualizarIngrediente_forzaIdDeUrlYRetorna404SiNoExiste() throws Exception {
        Ingrediente creado = new Ingrediente();
        creado.setNombre("Orégano");
        creado.setStock(4);
        creado = ingredienteRepository.save(creado);

        long totalAntes = ingredienteRepository.count();

        String updatePayload = """
                {
                  "id": 99999,
                  "nombre": "Orégano",
                  "stock": 20
                }
                """;

        mockMvc.perform(put("/api/v1/ingredientes/{id}", creado.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatePayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(creado.getId().intValue())))
                .andExpect(jsonPath("$.stock", is(20)));

        assertThat(ingredienteRepository.count()).isEqualTo(totalAntes);

        mockMvc.perform(put("/api/v1/ingredientes/{id}", 99999L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(updatePayload))
                .andExpect(status().isNotFound());
    }

    @Test
    void listarGerentes_noExponeContrasenia() throws Exception {
        mockMvc.perform(get("/api/v1/gerentes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))))
                .andExpect(jsonPath("$[0].nombre", is("Juan Pérez")))
                .andExpect(jsonPath("$[0].contrasenia").doesNotExist());
    }
}
