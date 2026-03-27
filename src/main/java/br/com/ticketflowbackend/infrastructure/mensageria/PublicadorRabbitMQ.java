package br.com.ticketflowbackend.infrastructure.mensageria;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class PublicadorRabbitMQ {

    private final RabbitTemplate rabbitTemplate;
    private final PropriedadesMensageria propriedadesMensageria;

    public PublicadorRabbitMQ(
            RabbitTemplate rabbitTemplate,
            PropriedadesMensageria propriedadesMensageria
    ) {
        this.rabbitTemplate = rabbitTemplate;
        this.propriedadesMensageria = propriedadesMensageria;
    }

    public void publicar(String tipo, String conteudo) {
        MensagemTicketflow mensagem = new MensagemTicketflow(tipo, conteudo, Instant.now());
        rabbitTemplate.convertAndSend(
                propriedadesMensageria.getNomeExchange(),
                propriedadesMensageria.getChaveRoteamento(),
                mensagem
        );
    }
}
