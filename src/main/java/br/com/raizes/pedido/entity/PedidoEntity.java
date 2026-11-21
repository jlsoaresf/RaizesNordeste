package br.com.raizes.pedido.entity;

import br.com.raizes.promocao.entity.PromocaoEntity;
import br.com.raizes.shared.security.entity.UsuarioEntity;
import br.com.raizes.unidade.entity.UnidadeEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

@Entity
@Table(name = "pedido")
public class PedidoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "unidade_id", nullable = false)
    public UnidadeEntity unidade;

    @Column(name = "canal_pedido", nullable = false)
    public String canalPedido;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    public UsuarioEntity usuario;

    @Column(name = "status", nullable = false)
    public String status;

    @PositiveOrZero(message = "Total não pode ser negativo")
    @Column(name = "total", precision = 10, scale = 2, nullable = false)
    public BigDecimal total = BigDecimal.ZERO;

    @Column(name = "forma_pagamento", nullable = false)
    public String formaPagamento;

    @Column(name = "transacao_pagamento_id", nullable = false)
    public String transacaoPagamentoId;

    @PositiveOrZero(message = "Desconto não pode ser negativo")
    @Column(name = "desconto", precision = 10, scale = 2, nullable = false)
    public BigDecimal desconto = BigDecimal.ZERO;

    @PositiveOrZero(message = "Pontos não podem ser negativos")
    @Column(name = "pontos", nullable = false)
    public Integer pontos = 0;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "promocao_id", nullable = false)
    public PromocaoEntity promocao;
}
