package com.fernando.recicla365.recicla365.dto;

public class DashboardDTO {
    private String nomeMaterial;
    private Double totalToneladas;

    public DashboardDTO(String nomeMaterial, Double totalToneladas) {
        this.nomeMaterial = nomeMaterial;
        this.totalToneladas = totalToneladas;
    }


    public String getNomeMaterial() { return nomeMaterial; }
    public void setNomeMaterial(String nomeMaterial) { this.nomeMaterial = nomeMaterial; }

    public Double getTotalToneladas() { return totalToneladas; }
    public void setTotalToneladas(Double totalToneladas) { this.totalToneladas = totalToneladas; }
}