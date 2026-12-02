package com.pruebafun.funcionarioweb.repository;


import com.pruebafun.funcionarioweb.model.Funcionarios;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<Funcionarios, Long> {
}
