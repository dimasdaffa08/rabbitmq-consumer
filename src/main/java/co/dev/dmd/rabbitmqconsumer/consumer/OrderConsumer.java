package co.dev.dmd.rabbitmqconsumer.consumer;

import co.dev.dmd.rabbitmqconsumer.model.dto.Order;
import com.rabbitmq.client.Channel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
public class OrderConsumer {

    @RabbitListener(queues = "order.queue", containerFactory = "rabbitListenerContainerFactory")
    public void consume(Order order, Channel channel, Message message) throws IOException {
        log.info("Received order: {}", order);

        try {
            Thread.sleep(1000);

            if (order.getOrderStatus().contains("FAILED")) {
                throw new RuntimeException("Simulated processing failure");
            }

            channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
            log.info("Order {} processed successfully", order.getOrderId());

        } catch (Exception e) {
            log.error("Error processing order: {}", order.getOrderId(), e);
            channel.basicReject(message.getMessageProperties().getDeliveryTag(), false);

            log.info("Sent message to DLQ");
        }
    }
}
