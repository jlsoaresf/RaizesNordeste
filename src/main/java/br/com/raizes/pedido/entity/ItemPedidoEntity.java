package br.com.raizes.pedido.entity;

import br.com.raizes.produto.entity.ProdutoEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

@Entity
@Table(name = "item_pedido")
public class ItemPedidoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "produto_id", nullable = false)
    public ProdutoEntity produto;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pedido_id", nullable = false)
    public PedidoEntity pedido;

    @PositiveOrZero(message = "Quantidade não pode ser negativo")
    @Column(name = "quantidade", nullable = false)
    public Integer quantidade = 0;

    @PositiveOrZero(message = "Total não pode ser negativo")
    @Column(name = "total", precision = 10, scale = 2, nullable = false)
    public BigDecimal total = BigDecimal.ZERO;
}
