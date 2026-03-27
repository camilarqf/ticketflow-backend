package br.com.ticketflowbackend.infrastructure.mensageria;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(PropriedadesMensageria.class)
public class RabbitMQConfig {

    @Bean
    Queue filaTicketflow(PropriedadesMensageria propriedadesMensageria) {
        return new Queue(propriedadesMensageria.getNomeFila(), true);
    }

    @Bean
    TopicExchange exchangeTicketflow(PropriedadesMensageria propriedadesMensageria) {
        return new TopicExchange(propriedadesMensageria.getNomeExchange(), true, false);
    }

    @Bean
    Binding vinculacaoTicketflow(
            Queue filaTicketflow,
            TopicExchange exchangeTicketflow,
            PropriedadesMensageria propriedadesMensageria
    ) {
        return BindingBuilder.bind(filaTicketflow)
                .to(exchangeTicketflow)
                .with(propriedadesMensageria.getChaveRoteamento());
    }

    @Bean
    MessageConverter conversorMensagem() {
        return new Jackson2JsonMessageConverter();
    }
}
