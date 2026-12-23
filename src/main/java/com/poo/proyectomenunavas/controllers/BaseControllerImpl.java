package com.poo.proyectomenunavas.controllers;

import com.poo.proyectomenunavas.entities.Base;
import com.poo.proyectomenunavas.services.BaseServiceImpl;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;

public abstract class BaseControllerImpl<E extends Base, S extends BaseServiceImpl<E, ID>, ID extends Serializable>
        implements BaseController<E, ID> {

    protected final S servicio;

    protected BaseControllerImpl(S servicio) {
        this.servicio = servicio;
    }

    @GetMapping("")
    @Override
    public ResponseEntity<?> getAll() throws Exception {
        return ResponseEntity.ok(servicio.findAll());
    }

    @GetMapping("/paged")
    @Override
    public ResponseEntity<?> getAll(Pageable pageable) throws Exception {
        return ResponseEntity.ok(servicio.findAll(pageable));
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<?> getOne(@PathVariable ID id) throws Exception {
        return ResponseEntity.ok(servicio.findById(id));
    }

    @PostMapping("")
    @Override
    public ResponseEntity<?> save(@Valid @RequestBody E entity) throws Exception {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.save(entity));
    }

    @PutMapping("/{id}")
    @Override
    public ResponseEntity<?> update(@PathVariable ID id, @Valid @RequestBody E entity) throws Exception {
        return ResponseEntity.ok(servicio.update(id, entity));
    }

    @DeleteMapping("/{id}")
    @Override
    public ResponseEntity<?> delete(@PathVariable ID id) throws Exception {
        servicio.delete(id);
        return ResponseEntity.noContent().build();
    }
}
