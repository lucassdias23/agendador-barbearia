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
public class ServicoResponseDTO {

    private Long id;
    private String nome;
    private BigDecimal precoBase;
    private Integer duracaoMinutos;
}
