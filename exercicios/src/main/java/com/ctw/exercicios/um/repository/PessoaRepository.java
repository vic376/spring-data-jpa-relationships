package com.ctw.exercicios.um.repository;

import com.ctw.exercicios.um.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
}
