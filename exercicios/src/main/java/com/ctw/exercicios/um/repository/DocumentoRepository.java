package com.ctw.exercicios.um.repository;

import com.ctw.exercicios.um.model.Documento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentoRepository extends JpaRepository<Documento, Long> {
}
