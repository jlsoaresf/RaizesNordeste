package br.com.raizes.shared.security.Entity;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "usuario")
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    public UUID id;

    @Column(name = "email", unique = true, nullable = false)
    public String email;

    @Column(name = "senha_hash", nullable = false)
    public String senhaHash;

    @Column(name = "ativo", nullable = false)
    public boolean ativo = true;

    @Column(name = "tipo", nullable = false)
    public String tipo;

    @CreationTimestamp
    @Column(name = "data_hora")
    public Instant dataHora;
}
