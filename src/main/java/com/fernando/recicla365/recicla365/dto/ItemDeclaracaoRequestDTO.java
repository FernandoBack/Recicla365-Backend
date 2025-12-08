package com.fernando.recicla365.recicla365.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ItemDeclaracaoRequestDTO {

    @NotNull(message = "O ID do material é obrigatório")
    private Long materialId;

    @NotNull(message = "A tonelada declarada é obrigatória")
    @Positive(message = "A tonelada deve ser maior que zero")
    private Double toneladasDeclaradas;

    public ItemDeclaracaoRequestDTO() {}

    public Long getMaterialId() { return materialId; }
    public void setMaterialId(Long materialId) { this.materialId = materialId; }

    public Double getToneladasDeclaradas() { return toneladasDeclaradas; }
    public void setToneladasDeclaradas(Double toneladasDeclaradas) { this.toneladasDeclaradas = toneladasDeclaradas; }
}