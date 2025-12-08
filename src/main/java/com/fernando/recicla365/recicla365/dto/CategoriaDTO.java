package com.fernando.recicla365.recicla365.dto;

import jakarta.validation.constraints.NotBlank;

public class CategoriaDTO {

    private Long id;

    @NotBlank(message = "O nome da categoria é obrigatório")
    private String nome;

    private String descricao;
    private Long categoriaPaiId;
    private String nomeCategoriaPai;

    public CategoriaDTO() {}

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Long getCategoriaPaiId() { return categoriaPaiId; }
    public void setCategoriaPaiId(Long categoriaPaiId) { this.categoriaPaiId = categoriaPaiId; }

    public String getNomeCategoriaPai() { return nomeCategoriaPai; }
    public void setNomeCategoriaPai(String nomeCategoriaPai) { this.nomeCategoriaPai = nomeCategoriaPai; }
}