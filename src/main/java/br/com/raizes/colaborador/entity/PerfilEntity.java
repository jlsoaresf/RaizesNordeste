package br.com.raizes.colaborador.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "perfil")
public class PerfilEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "perfil", unique = true, nullable = false)
    public String perfil;
}
