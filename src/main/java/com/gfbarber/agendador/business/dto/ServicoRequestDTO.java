package com.gfbarber.agendador.business.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ServicoRequestDTO {

    private String nome;
    private Integer duracaoMinutos;
    private BigDecimal precoBase;
}
