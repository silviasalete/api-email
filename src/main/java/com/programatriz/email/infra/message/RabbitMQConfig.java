package com.programatriz.email.infra.message;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.listener.ConditionalRejectingErrorHandler;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    private static final Logger LOGGER = LoggerFactory.getLogger(RabbitMQConfig.class);
    @Value("${rabbitmq.queue.email.valid.fail}")
    private String queueName;

    @Bean
    public Queue queue() {
        return new Queue(queueName, true);
    }

    @Bean
    public AmqpTemplate amqpTemplate(RabbitTemplate template) {
        template.setMessageConverter(converter());
        return template;
    }

    @Bean
    public Jackson2JsonMessageConverter converter() {
        return new Jackson2JsonMessageConverter();
    }

    /**
     * Container factory para tratar exceptions nos listeners
     */
    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory) {

        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);

        // Configura o mesmo conversor de mensagens do producer
        factory.setMessageConverter(converter());

        // Intervalo de retry caso a fila ainda não exista
        factory.setRecoveryInterval(5000L);

        // Tratamento de erros (log, alerta, etc.)
        factory.setErrorHandler(new ConditionalRejectingErrorHandler(t -> {
            LOGGER.error("ERRO NO RABBITMQ NA CLASSE RabbitMQConfig {}",t.getMessage());
            return false;
        }));

        return factory;
    }
}
