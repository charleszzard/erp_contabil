package com.erpcontabil.api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore; // <--- IMPORTANTE: Importação adicionada
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "lancamentos")
public class Lancamento {

    @EqualsAndHashCode.Include
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ToString.Exclude
    @ManyToOne @JoinColumn(name = "tenant_id", nullable = false)
    private Tenant tenant;

    @ManyToOne @JoinColumn(name = "empresa_id", nullable = false)
    private Empresa empresa;

    @Column(name = "data_lancamento", nullable = false)
    private LocalDate dataLancamento;

    private String historico;

    @Column(name = "valor_total", nullable = false)
    private BigDecimal valorTotal;

    @CreationTimestamp
    private LocalDateTime criadoEm;

    // Isso evita que ele entre nos itens, volte pro lançamento, entre nos itens de novo... (Loop Infinito)
    @JsonIgnore 
    @OneToMany(mappedBy = "lancamento", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LancamentoItem> itens = new ArrayList<>();
}