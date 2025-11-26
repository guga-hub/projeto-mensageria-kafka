package com.guga.hub.kafka.producer.shared.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class PagamentoDTO {
    private Integer numero;
    private String descricao;
    private BigDecimal valor;
}
