package com.fernando.recicla365.recicla365.dto;

import java.time.LocalDate;
import java.util.List;

public class DeclaracaoResponseDTO {

    private Long id;
    private String nomeCliente;
    private LocalDate dataDeclaracao;
    private LocalDate dataInicial;
    private LocalDate dataFinal;
    private Double totalMateriais;
    private Double totalCompensacao;
    private List<ItemResponseDTO> itens;

    public DeclaracaoResponseDTO() {}

    // Inner class para o item de resposta
    public static class ItemResponseDTO {
        private String nomeMaterial;
        private Double toneladasDeclaradas;
        private Double toneladasCompensacao;

        public ItemResponseDTO() {}
        public ItemResponseDTO(String nomeMaterial, Double toneladasDeclaradas, Double toneladasCompensacao) {
            this.nomeMaterial = nomeMaterial;
            this.toneladasDeclaradas = toneladasDeclaradas;
            this.toneladasCompensacao = toneladasCompensacao;
        }

        public String getNomeMaterial() { return nomeMaterial; }
        public void setNomeMaterial(String nomeMaterial) { this.nomeMaterial = nomeMaterial; }
        public Double getToneladasDeclaradas() { return toneladasDeclaradas; }
        public void setToneladasDeclaradas(Double toneladasDeclaradas) { this.toneladasDeclaradas = toneladasDeclaradas; }
        public Double getToneladasCompensacao() { return toneladasCompensacao; }
        public void setToneladasCompensacao(Double toneladasCompensacao) { this.toneladasCompensacao = toneladasCompensacao; }
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }
    public LocalDate getDataDeclaracao() { return dataDeclaracao; }
    public void setDataDeclaracao(LocalDate dataDeclaracao) { this.dataDeclaracao = dataDeclaracao; }
    public LocalDate getDataInicial() { return dataInicial; }
    public void setDataInicial(LocalDate dataInicial) { this.dataInicial = dataInicial; }
    public LocalDate getDataFinal() { return dataFinal; }
    public void setDataFinal(LocalDate dataFinal) { this.dataFinal = dataFinal; }
    public Double getTotalMateriais() { return totalMateriais; }
    public void setTotalMateriais(Double totalMateriais) { this.totalMateriais = totalMateriais; }
    public Double getTotalCompensacao() { return totalCompensacao; }
    public void setTotalCompensacao(Double totalCompensacao) { this.totalCompensacao = totalCompensacao; }
    public List<ItemResponseDTO> getItens() { return itens; }
    public void setItens(List<ItemResponseDTO> itens) { this.itens = itens; }
}