package com.erpcontabil.api.entity;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.util.UUID;

@Getter @Setter @ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "plano_contas")
public class PlanoConta {

    @EqualsAndHashCode.Include
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ToString.Exclude
    @ManyToOne @JoinColumn(name = "tenant_id")
    private Tenant tenant;

    private String codigo; // Ex: "1.01"
    private String nome;   // Ex: "Caixa"
    private String tipo;   // ATIVO, PASSIVO...
    
    @Column(name = "aceita_lancamento")
    private Boolean aceitaLancamento;
}