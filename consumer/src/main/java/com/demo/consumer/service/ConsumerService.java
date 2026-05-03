package com.demo.consumer.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void consumeMsg(String msg){
        System.out.println("Consumed Message: " + msg);
    }

}
