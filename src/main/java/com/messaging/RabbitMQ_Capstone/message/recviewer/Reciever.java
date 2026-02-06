package com.messaging.RabbitMQ_Capstone.message.recviewer;

import org.springframework.amqp.core.Message;
import org.springframework.stereotype.Service;

@Service
public interface Reciever {
    Message getLatestMessage();
}
