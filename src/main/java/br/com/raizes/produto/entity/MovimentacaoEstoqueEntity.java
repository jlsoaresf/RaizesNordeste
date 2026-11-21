package br.com.raizes.produto.entity;

import br.com.raizes.shared.security.entity.UsuarioEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "movimentacao_estoque")
public class MovimentacaoEstoqueEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "produto_id", nullable = false)
    public ProdutoEntity produto;

    @PositiveOrZero(message = "Quantidade não pode ser negativo")
    @Column(name = "quantidade", nullable = false)
    public Integer quantidade = 0;

    @Column(name = "operacao", nullable = false)
    public String operacao;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    public UsuarioEntity usuario;

    @CreationTimestamp
    @Column(name = "data_hora")
    public Instant dataHora;
}
