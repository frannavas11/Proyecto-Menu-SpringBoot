package com.poo.proyectomenunavas;

import com.poo.proyectomenunavas.entities.Ingrediente;
import com.poo.proyectomenunavas.entities.audit.Revision;
import com.poo.proyectomenunavas.repositories.IngredienteRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hibernate.envers.AuditReader;
import org.hibernate.envers.AuditReaderFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class EnversAuditIntegrationTest {

    @Autowired
    private IngredienteRepository ingredienteRepository;

    @Autowired
    private TransactionTemplate transactionTemplate;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void crearYModificarIngrediente_generaRevisionesEnvers() {
        Long ingredienteId = transactionTemplate.execute(status -> {
            Ingrediente ing = new Ingrediente();
            ing.setNombre("Pimentón Ahumado");
            ing.setStock(6);
            return ingredienteRepository.save(ing).getId();
        });

        assertThat(ingredienteId).isNotNull();

        transactionTemplate.executeWithoutResult(status -> {
            Ingrediente existente = ingredienteRepository.findById(ingredienteId).orElseThrow();
            existente.setStock(15);
            ingredienteRepository.save(existente);
        });

        transactionTemplate.executeWithoutResult(status -> {
            AuditReader auditReader = AuditReaderFactory.get(entityManager);
            List<Number> revisiones = auditReader.getRevisions(Ingrediente.class, ingredienteId);

            assertThat(revisiones).hasSizeGreaterThanOrEqualTo(2);

            Ingrediente estadoInicial = auditReader.find(Ingrediente.class, ingredienteId, revisiones.get(0));
            Ingrediente estadoActualizado = auditReader.find(Ingrediente.class, ingredienteId, revisiones.get(1));

            assertThat(estadoInicial.getStock()).isEqualTo(6);
            assertThat(estadoActualizado.getStock()).isEqualTo(15);

            Revision infoRevision = auditReader.findRevision(Revision.class, revisiones.get(1));
            assertThat(infoRevision.getDate()).isNotNull();
            assertThat(infoRevision.getActor()).isEqualTo("system");
        });
    }
}
