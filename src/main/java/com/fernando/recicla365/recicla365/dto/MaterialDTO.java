package com.fernando.recicla365.recicla365.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class MaterialDTO {

    private Long id;

    @NotBlank(message = "O nome do material é obrigatório")
    private String nome;

    @NotBlank(message = "A unidade de medida é obrigatória (ex: KG, UN)")
    private String unidadeMedida;


    @NotNull(message = "O percentual de compensação é obrigatório")
    @DecimalMin(value = "0.0001", message = "O percentual deve ser maior que zero")
    private BigDecimal percentualCompensacao;

    @NotNull(message = "O ID da categoria é obrigatório")
    private Long categoriaId;

    private String nomeCategoria;

    public MaterialDTO() {}


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getUnidadeMedida() { return unidadeMedida; }
    public void setUnidadeMedida(String unidadeMedida) { this.unidadeMedida = unidadeMedida; }

    public BigDecimal getPercentualCompensacao() { return percentualCompensacao; }
    public void setPercentualCompensacao(BigDecimal percentualCompensacao) { this.percentualCompensacao = percentualCompensacao; }

    public Long getCategoriaId() { return categoriaId; }
    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }

    public String getNomeCategoria() { return nomeCategoria; }
    public void setNomeCategoria(String nomeCategoria) { this.nomeCategoria = nomeCategoria; }
}