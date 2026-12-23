package com.poo.proyectomenunavas.services;

import com.poo.proyectomenunavas.entities.Despensa;
import com.poo.proyectomenunavas.entities.Ingrediente;
import com.poo.proyectomenunavas.repositories.DespensaRepository;
import com.poo.proyectomenunavas.repositories.IngredienteRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class IngredienteServiceImpl extends BaseServiceImpl<Ingrediente, Long> implements IngredienteService {

    private final IngredienteRepository ingredienteRepository;
    private final DespensaRepository despensaRepository;

    public IngredienteServiceImpl(IngredienteRepository ingredienteRepository,
                                  DespensaRepository despensaRepository) {
        super(ingredienteRepository);
        this.ingredienteRepository = ingredienteRepository;
        this.despensaRepository = despensaRepository;
    }

    @Override
    @Transactional
    public Ingrediente save(Ingrediente entity) throws Exception {
        String nombreNormalizado = entity.getNombre() != null ? entity.getNombre().trim() : "";
        entity.setNombre(nombreNormalizado);

        if (ingredienteRepository.existsByNombreIgnoreCase(nombreNormalizado)) {
            throw new IllegalArgumentException("Ya existe un ingrediente registrado con el nombre: " + nombreNormalizado);
        }

        entity.setDespensa(resolverDespensaPorDefecto());
        return super.save(entity);
    }

    @Override
    @Transactional
    public Ingrediente update(Long id, Ingrediente entity) throws Exception {
        if (!ingredienteRepository.existsById(id)) {
            throw new EntityNotFoundException("No se encontró el registro con ID: " + id);
        }

        String nombreNormalizado = entity.getNombre() != null ? entity.getNombre().trim() : "";
        entity.setNombre(nombreNormalizado);

        if (ingredienteRepository.existsByNombreIgnoreCaseAndIdNot(nombreNormalizado, id)) {
            throw new IllegalArgumentException("Ya existe otro ingrediente registrado con el nombre: " + nombreNormalizado);
        }

        entity.setDespensa(resolverDespensaPorDefecto());
        return super.update(id, entity);
    }

    private Despensa resolverDespensaPorDefecto() {
        return despensaRepository.findById(1L)
                .orElseGet(() -> despensaRepository.findAll().stream().findFirst().orElse(null));
    }
}
