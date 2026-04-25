package com.ctw.exercicios.um.dto.request;

public record PessoaRequestDto(
        String nome,
        DocumentoRequestDto documento
) {}
