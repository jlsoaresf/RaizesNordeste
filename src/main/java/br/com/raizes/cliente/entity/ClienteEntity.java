package br.com.raizes.cliente.entity;

import br.com.raizes.shared.security.entity.UsuarioEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.UUID;

@Entity
@Table(name = "cliente")
public class ClienteEntity {

    @Id
    public UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "usuario_id")
    public UsuarioEntity usuario;

    @Column(name = "nome", unique = true, nullable = false)
    public String nome;

    @Column(name = "telefone")
    public String telefone;

    @Column(name = "endereco", nullable = false)
    public String endereco;

    @PositiveOrZero(message = "Pontos não podem ser negativos")
    @Column(name = "pontos", nullable = false)
    public Integer pontos = 0;
}
