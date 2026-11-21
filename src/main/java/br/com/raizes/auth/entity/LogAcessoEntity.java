package br.com.raizes.auth.entity;

import br.com.raizes.shared.security.entity.UsuarioEntity;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(name = "log_acesso")
public class LogAcessoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    public UsuarioEntity usuario;

    @CreationTimestamp
    @Column(name = "data_hora")
    public Instant dataHora;
}
