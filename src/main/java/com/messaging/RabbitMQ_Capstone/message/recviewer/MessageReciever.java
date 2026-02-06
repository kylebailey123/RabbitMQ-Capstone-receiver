package com.messaging.RabbitMQ_Capstone.message.recviewer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MessageReciever implements Reciever {

    private final RabbitTemplate rabbitTemplate;

    @Autowired
    public MessageReciever(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public Message getLatestMessage() {
        return rabbitTemplate.receive("q.messages.1");
    }

}