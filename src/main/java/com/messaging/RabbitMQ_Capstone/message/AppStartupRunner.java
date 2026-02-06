package com.messaging.RabbitMQ_Capstone.message;

import com.messaging.RabbitMQ_Capstone.message.recviewer.Reciever;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.amqp.core.Message;

@Component
@Slf4j
public class AppStartupRunner implements CommandLineRunner {
    private Reciever reciever;

    @Autowired
    public AppStartupRunner(Reciever reciever) {
        this.reciever = reciever;
    }

    @Override
    public void run(String... args) throws Exception {
       log.info("Receiving  messages");
        Message message = reciever.getLatestMessage();
        printMessage(message);
    }

    private void printMessage(Message message) throws InterruptedException {
        if (message != null) {
            log.info("Message received : {}", new String(message.getBody()));
            Thread.sleep(100);
            if (hasMoreMessages(message)){
                printMessage( reciever.getLatestMessage());
            }
        }
    }

    private boolean hasMoreMessages(Message message) {
        if (message != null) {
            Integer messageCount = message.getMessageProperties().getMessageCount();
            return messageCount != null && messageCount > 0;
        }
        return false;
    }
}
