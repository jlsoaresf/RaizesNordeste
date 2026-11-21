package br.com.raizes.colaborador.entity;

import br.com.raizes.shared.security.entity.UsuarioEntity;
import br.com.raizes.unidade.entity.UnidadeEntity;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "colaborador")
public class ColaboradorEntity {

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

    @Column(name = "matricula", unique = true, nullable = false)
    public String matricula;

    @Column(name = "cargo", nullable = false)
    public String cargo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "perfil_id", nullable = false)
    public PerfilEntity perfil;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "unidade_id", nullable = false)
    public UnidadeEntity unidade;
}
