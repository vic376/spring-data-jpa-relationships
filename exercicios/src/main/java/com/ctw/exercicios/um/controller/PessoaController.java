package com.ctw.exercicios.um.controller;


import com.ctw.exercicios.um.dto.request.PessoaRequestDto;
import com.ctw.exercicios.um.dto.response.PessoaResponseDto;
import com.ctw.exercicios.um.service.PessoaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    private final PessoaService service;

    public PessoaController(PessoaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PessoaResponseDto> cadastrar(@RequestBody PessoaRequestDto request) {
        return ResponseEntity.ok(service.cadastrar(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PessoaResponseDto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}