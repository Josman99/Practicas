package com.example.Seguridad.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Seguridad.model.AuthModel;
import com.example.Seguridad.repository.IAuthRepository;

@Service
public class AuthService {
    
    @Autowired
    IAuthRepository authRepository;

    public List<AuthModel> getAcces() {
        return (List<AuthModel>) authRepository.findAll();
    }
}
