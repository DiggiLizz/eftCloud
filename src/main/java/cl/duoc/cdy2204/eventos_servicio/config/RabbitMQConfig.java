package cl.duoc.cdy2204.eventos_servicio.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.Map;

@Configuration
public class RabbitMQConfig {
    @Bean public DirectExchange dlxExchange(){
        return new DirectExchange("dlx-exchange");
    }

    @Bean public Queue colaDlq(){
        return new Queue("colas.tickets.dlq", true);
    }

    @Bean public Binding dlxBinding(){
        return BindingBuilder.bind(colaDlq()).to(dlxExchange()).with("dlx-routing-key");
    }

    @Bean public Queue colaPrincipal(){
        return new Queue("colas.tickets.principal", true, false, false, Map.of("x-dead-letter-exchange","dlx-exchange","x-dead-letter-routing-key","dlx-routing-key"));
    }
}