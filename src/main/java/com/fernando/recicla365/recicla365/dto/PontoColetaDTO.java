package com.fernando.recicla365.recicla365.dto;

import java.util.List;

public record PontoColetaDTO(
        Long id,
        String nome,
        String descricao,
        EnderecoDTO endereco,
        List<String> tiposResiduos
) {
}

