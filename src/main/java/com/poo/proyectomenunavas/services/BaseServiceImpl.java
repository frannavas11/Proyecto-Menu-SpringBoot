package com.poo.proyectomenunavas.services;

import com.poo.proyectomenunavas.entities.Base;
import com.poo.proyectomenunavas.repositories.BaseRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.io.Serializable;
import java.util.List;

public abstract class BaseServiceImpl<E extends Base, ID extends Serializable>
        implements BaseService<E, ID> {

    protected final BaseRepository<E, ID> baseRepository;

    protected BaseServiceImpl(BaseRepository<E, ID> baseRepository) {
        this.baseRepository = baseRepository;
    }

    @Override
    @Transactional
    public List<E> findAll() throws Exception {
        return baseRepository.findAll();
    }

    @Override
    @Transactional
    public Page<E> findAll(Pageable pageable) throws Exception {
        return baseRepository.findAll(pageable);
    }

    @Override
    @Transactional
    public E findById(ID id) throws Exception {
        return baseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No se encontró el registro con ID: " + id));
    }

    @Override
    @Transactional
    public E save(E entity) throws Exception {
        return baseRepository.save(entity);
    }

    @Override
    @Transactional
    public E update(ID id, E entity) throws Exception {
        if (!baseRepository.existsById(id)) {
            throw new EntityNotFoundException("No se encontró el registro con ID: " + id);
        }
        if (id instanceof Long longId) {
            entity.setId(longId);
        }
        return baseRepository.save(entity);
    }

    @Override
    @Transactional
    public boolean delete(ID id) throws Exception {
        if (!baseRepository.existsById(id)) {
            throw new EntityNotFoundException("No se encontró el registro con ID: " + id);
        }
        baseRepository.deleteById(id);
        return true;
    }
}
