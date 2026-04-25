package com.ctw.exercicios.um.mapper;

import com.ctw.exercicios.um.dto.request.PessoaRequestDto;
import com.ctw.exercicios.um.dto.response.DocumentoResponseDto;
import com.ctw.exercicios.um.dto.response.PessoaResponseDto;
import com.ctw.exercicios.um.model.Documento;
import com.ctw.exercicios.um.model.Pessoa;
import org.springframework.stereotype.Component;

@Component
public class PessoaMapper {
    public Pessoa toModel(PessoaRequestDto request) {
        Pessoa pessoa = new Pessoa();
        pessoa.setNome(request.nome());

        Documento documento = new Documento();
        documento.setNumero(request.documento().numero());
        documento.setTipo(request.documento().tipo());
        documento.setPessoa(pessoa);

        pessoa.setDocumento(documento);
        return pessoa;
    }

    public PessoaResponseDto toResponse(Pessoa pessoa) {
        DocumentoResponseDto docResponse = new DocumentoResponseDto(
                pessoa.getDocumento().getId(),
                pessoa.getDocumento().getNumero(),
                pessoa.getDocumento().getTipo()
        );

        return new PessoaResponseDto(
                pessoa.getId(),
                pessoa.getNome(),
                docResponse
        );
    }
}
