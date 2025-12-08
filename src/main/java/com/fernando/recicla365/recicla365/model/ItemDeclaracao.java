package com.fernando.recicla365.recicla365.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "itens_declaracao")
public class ItemDeclaracao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "declaracao_id", nullable = false)
    private Declaracao declaracao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "material_id", nullable = false)
    private Material material;

    @Column(name = "percentual_compensacao", nullable = false)
    private BigDecimal percentualCompensacao;

    @Column(name = "toneladas_declaradas", nullable = false)
    private Double toneladasDeclaradas;

    @Column(name = "toneladas_compensacao", nullable = false)
    private Double toneladasCompensacao;

    public ItemDeclaracao() {}


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Declaracao getDeclaracao() { return declaracao; }
    public void setDeclaracao(Declaracao declaracao) { this.declaracao = declaracao; }

    public Material getMaterial() { return material; }
    public void setMaterial(Material material) { this.material = material; }

    public BigDecimal getPercentualCompensacao() { return percentualCompensacao; }
    public void setPercentualCompensacao(BigDecimal percentualCompensacao) { this.percentualCompensacao = percentualCompensacao; }

    public Double getToneladasDeclaradas() { return toneladasDeclaradas; }
    public void setToneladasDeclaradas(Double toneladasDeclaradas) { this.toneladasDeclaradas = toneladasDeclaradas; }

    public Double getToneladasCompensacao() { return toneladasCompensacao; }
    public void setToneladasCompensacao(Double toneladasCompensacao) { this.toneladasCompensacao = toneladasCompensacao; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemDeclaracao that = (ItemDeclaracao) o;
        return id != null && Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() { return getClass().hashCode(); }
}