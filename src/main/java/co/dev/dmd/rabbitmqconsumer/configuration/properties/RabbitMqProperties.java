package co.dev.dmd.rabbitmqconsumer.configuration.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "spring.rabbitmq")
public class RabbitMqProperties {

    private String staticExchange;

    private String staticQueue;

    private String staticRoutingKey;

    private String host;

    private int port;

    private String virtualHost;

    private String username;

    private String password;
}
