package com.guga.hub.kafka.producer.application.controller;

import com.guga.hub.kafka.producer.application.service.PagamentoService;
import com.guga.hub.kafka.producer.shared.dto.PagamentoDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pagamentos")
@RequiredArgsConstructor
public class PagamentoController {

    private final PagamentoService pagamentoService;

    @PostMapping
    public String integrarPagamento(@RequestBody @Validated PagamentoDTO pagamentoDTO){
        return pagamentoService.integrarpagamento(pagamentoDTO);
    }
}
