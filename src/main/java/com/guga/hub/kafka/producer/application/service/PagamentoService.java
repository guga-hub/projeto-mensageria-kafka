package com.guga.hub.kafka.producer.application.service;

import com.guga.hub.kafka.producer.domain.producer.PagamentoRequestProducer;
import com.guga.hub.kafka.producer.shared.dto.PagamentoDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PagamentoService {

    private final PagamentoRequestProducer pagamentoRequestProducer;

    public String integrarpagamento (PagamentoDTO pagamentoDTO){
        try{
            return pagamentoRequestProducer.sendMessage(pagamentoDTO);
        } catch (Exception e){
            return "Erro ao solicitar pagamento: " + e.getMessage();
        }
    }
}
