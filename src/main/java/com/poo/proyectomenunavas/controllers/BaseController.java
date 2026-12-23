package com.poo.proyectomenunavas.controllers;

import com.poo.proyectomenunavas.entities.Base;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.io.Serializable;

public interface BaseController<E extends Base, ID extends Serializable> {
    ResponseEntity<?> getAll() throws Exception;
    ResponseEntity<?> getAll(Pageable pageable) throws Exception;
    ResponseEntity<?> getOne(@PathVariable ID id) throws Exception;
    ResponseEntity<?> save(@Valid @RequestBody E entity) throws Exception;
    ResponseEntity<?> update(@PathVariable ID id, @Valid @RequestBody E entity) throws Exception;
    ResponseEntity<?> delete(@PathVariable ID id) throws Exception;
}
