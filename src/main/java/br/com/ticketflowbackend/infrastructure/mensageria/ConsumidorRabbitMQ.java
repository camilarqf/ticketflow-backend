package br.com.ticketflowbackend.infrastructure.mensageria;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ConsumidorRabbitMQ {

    private static final Logger log = LoggerFactory.getLogger(ConsumidorRabbitMQ.class);

    @RabbitListener(queues = "${mensageria.nome-fila}")
    public void consumir(MensagemTicketflow mensagem) {
        log.info(
                "Mensagem recebida. tipo={}, criadoEm={}",
                mensagem.getTipo(),
                mensagem.getCriadoEm()
        );
    }
}
