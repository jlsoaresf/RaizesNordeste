package br.com.raizes.pedido.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "log_pedido")
public class LogPedidoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pedido_id", nullable = false)
    public PedidoEntity pedido;

    @Column(name = "atividade", nullable = false)
    public String atividade;

    @Column(name = "informacao", nullable = false)
    public String informacao;

    @CreationTimestamp
    @Column(name = "data_hora")
    public Instant dataHora;
}
