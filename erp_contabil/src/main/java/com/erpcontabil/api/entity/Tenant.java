package com.erpcontabil.api.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@ToString // Lombok gera Getters, Setters, ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "tenants")
public class Tenant {

    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // Gera UUID automaticamente
    private UUID id;

    @Column(nullable = false)
    private String nomeFantasia;

    @Column(nullable = false, unique = true, length = 14)
    private String cnpj;

    @CreationTimestamp // O Hibernate preenche a data de criação sozinho
    @Column(name = "criado_em", updatable = false)
    private LocalDateTime criadoEm;
}