package com.fernando.recicla365.recicla365.dto;

// Pode colocar este record no mesmo arquivo para simplificar
public record EnderecoDTO(
        String cep,
        String logradouro,
        String numero,
        String bairro,
        String cidade,
        String uf
) {}
