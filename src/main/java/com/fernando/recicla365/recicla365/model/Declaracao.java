package com.fernando.recicla365.recicla365.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "declaracoes")
public class Declaracao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @Column(name = "data_declaracao", nullable = false)
    private LocalDate dataDeclaracao;

    @Column(name = "data_inicial_periodo", nullable = false)
    private LocalDate dataInicialPeriodo;

    @Column(name = "data_final_periodo", nullable = false)
    private LocalDate dataFinalPeriodo;

    @Column(name = "total_materiais")
    private Double totalMateriais;

    @Column(name = "total_compensacao")
    private Double totalCompensacao;

    @OneToMany(mappedBy = "declaracao", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemDeclaracao> itens = new ArrayList<>();

    public Declaracao() {}


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public LocalDate getDataDeclaracao() { return dataDeclaracao; }
    public void setDataDeclaracao(LocalDate dataDeclaracao) { this.dataDeclaracao = dataDeclaracao; }

    public LocalDate getDataInicialPeriodo() { return dataInicialPeriodo; }
    public void setDataInicialPeriodo(LocalDate dataInicialPeriodo) { this.dataInicialPeriodo = dataInicialPeriodo; }

    public LocalDate getDataFinalPeriodo() { return dataFinalPeriodo; }
    public void setDataFinalPeriodo(LocalDate dataFinalPeriodo) { this.dataFinalPeriodo = dataFinalPeriodo; }

    public Double getTotalMateriais() { return totalMateriais; }
    public void setTotalMateriais(Double totalMateriais) { this.totalMateriais = totalMateriais; }

    public Double getTotalCompensacao() { return totalCompensacao; }
    public void setTotalCompensacao(Double totalCompensacao) { this.totalCompensacao = totalCompensacao; }

    public List<ItemDeclaracao> getItens() { return itens; }
    public void setItens(List<ItemDeclaracao> itens) { this.itens = itens; }


    public void adicionarItem(ItemDeclaracao item) {
        itens.add(item);
        item.setDeclaracao(this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Declaracao that = (Declaracao) o;
        return id != null && Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() { return getClass().hashCode(); }
}