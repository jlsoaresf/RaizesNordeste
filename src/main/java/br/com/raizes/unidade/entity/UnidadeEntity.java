package br.com.raizes.unidade.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "unidade")
public class UnidadeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "nome", unique = true, nullable = false)
    public String nome;

    @Column(name = "email", unique = true, nullable = false)
    public String email;

    @Column(name = "telefone")
    public String telefone;

    @Column(name = "ativo", nullable = false)
    public boolean ativo = true;

    @Column(name = "endereco", nullable = false)
    public String endereco;

    @Column(name = "cidade", nullable = false)
    public String cidade;

    @Column(name = "estado", nullable = false)
    public String estado;
}
