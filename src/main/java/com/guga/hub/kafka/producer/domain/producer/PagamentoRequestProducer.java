package com.guga.hub.kafka.producer.domain.producer;

import com.guga.hub.kafka.producer.shared.dto.PagamentoDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class PagamentoRequestProducer {

    private final ObjectMapper objectMapper;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${topicos.pagamento.request.topic}")
    private String topicoPagamentoRequest;

    public String sendMessage(PagamentoDTO pagamento){
        var conteudo = objectMapper.writeValueAsString(pagamento);
        kafkaTemplate.send(topicoPagamentoRequest, conteudo);
        return "Pagamento enviado para processamento";
    }
}
