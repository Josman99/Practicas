package com.example.pago.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.pago.model.PagoModel;
import com.example.pago.repository.IPagoRepository;

@Service
public class PagoService {

    @Autowired
    IPagoRepository pagoRepository;

    public List<PagoModel> getAll(){
        return (List<PagoModel>) pagoRepository.findAll();
    }
    
}
