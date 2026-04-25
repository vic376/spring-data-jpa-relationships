package com.ctw.exercicios.um.service;

import com.ctw.exercicios.um.dto.request.PessoaRequestDto;
import com.ctw.exercicios.um.dto.response.PessoaResponseDto;
import com.ctw.exercicios.um.mapper.PessoaMapper;
import com.ctw.exercicios.um.model.Pessoa;
import com.ctw.exercicios.um.repository.PessoaRepository;
import org.springframework.stereotype.Service;

@Service
public class PessoaService {

    private final PessoaRepository repository;
    private final PessoaMapper mapper;


    public PessoaService(PessoaRepository repository, PessoaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public PessoaResponseDto cadastrar(PessoaRequestDto request) {
        Pessoa pessoa = mapper.toModel(request);
        Pessoa salva = repository.save(pessoa);
        return mapper.toResponse(salva);
    }

    public PessoaResponseDto buscarPorId(Long id) {
        Pessoa pessoa = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));
        return mapper.toResponse(pessoa);
    }
}
