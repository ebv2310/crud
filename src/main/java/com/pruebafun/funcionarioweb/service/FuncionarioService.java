package com.pruebafun.funcionarioweb.service;

import com.pruebafun.funcionarioweb.model.Funcionarios;
import com.pruebafun.funcionarioweb.poo.Administrativo;
import com.pruebafun.funcionarioweb.poo.Analista;
import com.pruebafun.funcionarioweb.poo.Funcionario;
import com.pruebafun.funcionarioweb.poo.Programador;
import com.pruebafun.funcionarioweb.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FuncionarioService {
    private FuncionarioRepository funcionarioRepository;
    public FuncionarioService(FuncionarioRepository funcionarioRepository){
        this.funcionarioRepository = funcionarioRepository;
    }
    public List<Funcionarios> listarTodos(){
        return funcionarioRepository.findAll();
    }
    public Funcionarios buscarPorId(Long id){
        return funcionarioRepository.findById(id).orElse(null);
    }
    public Funcionarios guardar(Funcionarios funcionarios){
        return funcionarioRepository.save(funcionarios);
    }
    public Funcionarios actualizar(Long id, Funcionarios funcionarios){
        if(!funcionarioRepository.existsById(id)){
            return null;
        }
        funcionarios.setId_funcionario(id);
        return funcionarioRepository.save(funcionarios);
    }
    public void eliminar(Long id){
        if(funcionarioRepository.existsById(id)){
            funcionarioRepository.deleteById(id);
        }
    }

    public double calcularBono(Long id){
        Funcionarios datos = funcionarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionario no encontrado"));
        Funcionario funcionario = null;
        if (datos.getPuesto().equalsIgnoreCase("Programador")) {
            funcionario = new Programador(
                    datos.getNombre(),
                    datos.getCorreo(),
                    datos.getPuesto(),
                    datos.getSalario()
            );
        }else if (datos.getPuesto().equalsIgnoreCase("Analista")) {
            funcionario = new Analista(
                    datos.getNombre(),
                    datos.getCorreo(),
                    datos.getPuesto(),
                    datos.getSalario()
            );
        } else {
            funcionario = new Administrativo(
                    datos.getNombre(),
                    datos.getCorreo(),
                    datos.getPuesto(),
                    datos.getSalario()
            );
        }

        return funcionario.calcularBono();
    }

    public double calcularBono(Long id, double porcentaje){
        Funcionarios datos = funcionarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionario no encontrado"));
        Funcionario funcionario = new Administrativo(
                datos.getNombre(),
                datos.getCorreo(),
                datos.getPuesto(),
                datos.getSalario()
        );
        return funcionario.calcularBono(porcentaje);
    }

}
