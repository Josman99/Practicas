package com.example.pago.repository;

import org.springframework.data.repository.CrudRepository;

import com.example.pago.model.PagoModel;

public interface IPagoRepository extends CrudRepository<PagoModel, Long> {
    
}
