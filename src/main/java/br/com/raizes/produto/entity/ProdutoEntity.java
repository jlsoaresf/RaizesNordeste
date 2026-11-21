package br.com.raizes.produto.entity;

import br.com.raizes.unidade.entity.UnidadeEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

@Entity
@Table(name = "produto")
public class ProdutoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "unidade_id", nullable = false)
    public UnidadeEntity unidade;

    @Column(name = "nome", nullable = false)
    public String nome;

    @PositiveOrZero(message = "Valor não pode ser negativo")
    @Column(name = "valor", precision = 10, scale = 2, nullable = false)
    public BigDecimal valor = BigDecimal.ZERO;

    @PositiveOrZero(message = "Quantidade não pode ser negativo")
    @Column(name = "quantidade", nullable = false)
    public Integer quantidade = 0;

    @Column(name = "ativo", nullable = false)
    public boolean ativo = true;
}
