package com.example.pago.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.pago.model.PagoModel;
import com.example.pago.service.PagoService;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/pago")
public class PagoController {
    @Autowired
    PagoService pagoService;

    @GetMapping("/get-all")
    public List<PagoModel> get() {
        return pagoService.getAll();
    }
    
}
