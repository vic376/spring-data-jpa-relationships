package com.ctw.exercicios.um.dto.response;

public record PessoaResponseDto(
        Long id,
        String nome,
        DocumentoResponseDto documento
) {}