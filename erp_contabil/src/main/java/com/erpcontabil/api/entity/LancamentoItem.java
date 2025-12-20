package com.erpcontabil.api.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

// ADICIONNADO ESTES DOIS IMPORTS:
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.util.UUID;

@Getter @Setter @ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "lancamento_itens")
public class LancamentoItem {

    @EqualsAndHashCode.Include
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ToString.Exclude
    @ManyToOne
    @JoinColumn(name = "lancamento_id", nullable = false)
    private Lancamento lancamento;

    @ManyToOne
    @JoinColumn(name = "conta_id", nullable = false)
    private PlanoConta conta;

    // CORREÇÃO:
    @Column(name = "tipo_partida", nullable = false)
    @JdbcTypeCode(SqlTypes.CHAR) // Força o Hibernate a entender que é CHAR, não VARCHAR
    private String tipoPartida;

    @Column(nullable = false)
    private BigDecimal valor;
}