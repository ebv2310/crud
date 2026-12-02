package com.pruebafun.funcionarioweb.restcontroller;

import com.pruebafun.funcionarioweb.model.Departamentos;
import com.pruebafun.funcionarioweb.service.DepartamentoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/departamentos")
@CrossOrigin(origins = {
        "http://localhost:5173",
        "http://localhost:5174"
})
public class DepartamentoRestController {

    private DepartamentoService departamentoService;

    public DepartamentoRestController(
            DepartamentoService departamentoService) {
        this.departamentoService = departamentoService;
    }

    @GetMapping
    public List<Departamentos> listarDepartamentos(){
        return departamentoService.listarTodos();
    }
}