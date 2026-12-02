package com.pruebafun.funcionarioweb.restcontroller;


import com.pruebafun.funcionarioweb.model.Funcionarios;
import com.pruebafun.funcionarioweb.service.FuncionarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/funcionarios")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174"})
public class FuncionarioRestController {
private FuncionarioService funcionarioService;
public FuncionarioRestController(FuncionarioService funcionarioService) {
    this.funcionarioService = funcionarioService;
}
@GetMapping
    public List<Funcionarios> listarFuncionarios() {
    return funcionarioService.listarTodos();
}
@GetMapping("/{id}")
    public Funcionarios buscarFuncionarioPorId(@PathVariable Long id) {
return funcionarioService.buscarPorId(id);
}

@GetMapping("/{id}/bono")
    public double calcularBono(@PathVariable Long id) {
        return funcionarioService.calcularBono(id);
    }
    @GetMapping("/{id}/bono/personalizado")
    public double calcularBono(@PathVariable Long id, @RequestParam double porcentaje) {
        return funcionarioService.calcularBono(id,  porcentaje);
    }
@PostMapping
    public Funcionarios guardarFuncionario(@RequestBody Funcionarios funcionarios) {
    return funcionarioService.guardar(funcionarios);
}

@PutMapping("/{id}")
public Funcionarios actualizarFuncionario(@PathVariable Long id, @RequestBody Funcionarios funcionarios) {
    return funcionarioService.actualizar(id, funcionarios);
}

@DeleteMapping("/{id}")
    public void eliminarFuncionario(@PathVariable Long id) {
     funcionarioService.eliminar(id);
}
}
