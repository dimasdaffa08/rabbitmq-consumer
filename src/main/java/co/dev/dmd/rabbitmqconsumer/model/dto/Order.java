package co.dev.dmd.rabbitmqconsumer.model.dto;

import lombok.Data;

@Data
public class Order {

    private String orderId;

    private String orderDetail;

    private String orderStatus;
}
