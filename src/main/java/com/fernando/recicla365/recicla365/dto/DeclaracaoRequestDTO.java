package com.fernando.recicla365.recicla365.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotEmpty;
import java.time.LocalDate;
import java.util.List;

public class DeclaracaoRequestDTO {

    @NotNull(message = "O cliente é obrigatório")
    private Long clienteId;

    @NotNull(message = "Data inicial é obrigatória")
    private LocalDate dataInicial;

    @NotNull(message = "Data final é obrigatória")
    private LocalDate dataFinal;

    @Valid
    @NotEmpty(message = "A declaração deve ter pelo menos um item")
    private List<ItemDeclaracaoRequestDTO> itens;

    public DeclaracaoRequestDTO() {}

    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }

    public LocalDate getDataInicial() { return dataInicial; }
    public void setDataInicial(LocalDate dataInicial) { this.dataInicial = dataInicial; }

    public LocalDate getDataFinal() { return dataFinal; }
    public void setDataFinal(LocalDate dataFinal) { this.dataFinal = dataFinal; }

    public List<ItemDeclaracaoRequestDTO> getItens() { return itens; }
    public void setItens(List<ItemDeclaracaoRequestDTO> itens) { this.itens = itens; }
}