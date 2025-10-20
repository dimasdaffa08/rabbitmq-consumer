package co.dev.dmd.rabbitmqconsumer.consumer;

import co.dev.dmd.rabbitmqconsumer.model.dto.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrderDynamicConsumer {

    @RabbitListener(queues = "order.dynamic.queue")
    public void consume(Order order) {
        log.info("Received order dynamic: {}", order);

        try {
            Thread.sleep(1000);
            log.info("Order dynamic {} processed successfully", order.getOrderId());
        } catch (InterruptedException e) {
            log.error("Error processing order dynamic: {}", order.getOrderId(), e);
        }
    }
}
