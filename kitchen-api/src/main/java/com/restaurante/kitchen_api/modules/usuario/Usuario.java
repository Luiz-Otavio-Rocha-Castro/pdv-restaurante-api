package com.restaurante.kitchen_api.modules.usuario;

import org.hibernate.annotations.TenantId;

import com.restaurante.kitchen_api.modules.usuario.enums.PerfilUsuario;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @TenantId
    @Column(name = "id_empresa", nullable = false)
    private Long idEmpresa;

    @Column(unique = true, nullable = false)
    private String login;

    private String password;

    private String nome;

    @Enumerated(EnumType.STRING)
    private PerfilUsuario perfil;
}
