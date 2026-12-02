package com.pruebafun.funcionarioweb.repository;

import com.pruebafun.funcionarioweb.model.Departamentos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartamentoRepository extends JpaRepository<Departamentos, Long> {
}
