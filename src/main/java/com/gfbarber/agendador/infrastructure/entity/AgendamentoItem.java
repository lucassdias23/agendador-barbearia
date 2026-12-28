package com.gfbarber.agendador.infrastructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "agendamento_item")
public class AgendamentoItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "agendamento_id")
    private Long agendamentoId;

    @Column(name = "servico_id")
    private Long servicoId;

    @Column(name = "nome_servico_snapshot")
    private String nomeServico;

    @Column(name = "duracao_minutos_snapshot")
    private Integer duracaoMinutos;

    @Column(name = "preco_cobrado_snapshot")
    private BigDecimal valorCobrado;
}
