package br.com.raizes.promocao.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "promocao")
public class PromocaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "nome", nullable = false)
    public String nome;

    @Column(name = "promocao", nullable = false)
    public String promocao;

    @PositiveOrZero(message = "Desconto não pode ser negativo")
    @Column(name = "desconto", precision = 10, scale = 2, nullable = false)
    public BigDecimal desconto = BigDecimal.ZERO;

    @Column(name = "data_hora_inicio")
    public Instant dataHoraInicio;

    @Column(name = "data_hora_fim")
    public Instant dataHoraFim;
}
