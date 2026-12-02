package com.pruebafun.funcionarioweb.service;

import com.pruebafun.funcionarioweb.model.Departamentos;
import com.pruebafun.funcionarioweb.repository.DepartamentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartamentoService {
    private DepartamentoRepository departamentoRepository;
    public DepartamentoService(DepartamentoRepository departamentoRepository) {
        this.departamentoRepository = departamentoRepository;
    }
    public List<Departamentos> listarTodos(){
        return departamentoRepository.findAll();
    }

}
