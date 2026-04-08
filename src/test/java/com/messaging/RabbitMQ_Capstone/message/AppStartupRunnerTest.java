package com.messaging.RabbitMQ_Capstone.message;

import com.messaging.RabbitMQ_Capstone.message.recviewer.Reciever;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageProperties;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AppStartupRunnerTest {

    @Mock
    private Reciever reciever;

    @InjectMocks
    private AppStartupRunner appStartupRunner;

    private Message createMessage(String body, int messageCount) {
        MessageProperties props = new MessageProperties();
        props.setMessageCount(messageCount);
        return new Message(body.getBytes(), props);
    }

    @Test
    void run_whenNoMessages_shouldHandleNullGracefully() throws Exception {
        when(reciever.getLatestMessage()).thenReturn(null);

        appStartupRunner.run();

        verify(reciever, times(1)).getLatestMessage();
    }

    @Test
    void run_whenSingleMessage_shouldPrintMessage() throws Exception {
        Message message = createMessage("Hello World", 0);
        when(reciever.getLatestMessage()).thenReturn(message);

        appStartupRunner.run();

        verify(reciever, times(1)).getLatestMessage();
    }

    @Test
    void run_whenMultipleMessages_shouldPrintAllMessages() throws Exception {
        Message firstMessage = createMessage("First message", 1);
        Message secondMessage = createMessage("Second message", 0);

        when(reciever.getLatestMessage())
                .thenReturn(firstMessage)
                .thenReturn(secondMessage);

        appStartupRunner.run();

        verify(reciever, times(2)).getLatestMessage();
    }

    @Test
    void run_whenMultipleMessagesInQueue_shouldRecurseUntilNoMore() throws Exception {
        Message msg1 = createMessage("Message 1", 2);
        Message msg2 = createMessage("Message 2", 1);
        Message msg3 = createMessage("Message 3", 0);

        when(reciever.getLatestMessage())
                .thenReturn(msg1)
                .thenReturn(msg2)
                .thenReturn(msg3);

        appStartupRunner.run();

        verify(reciever, times(3)).getLatestMessage();
    }

    @Test
    void run_whenMessageCountIsNull_shouldStopAfterFirstMessage() throws Exception {
        MessageProperties props = new MessageProperties();
        // messageCount defaults to null
        Message message = new Message("Only message".getBytes(), props);

        when(reciever.getLatestMessage()).thenReturn(message);

        appStartupRunner.run();

        verify(reciever, times(1)).getLatestMessage();
    }

    @Test
    void run_whenSecondMessageIsNull_shouldStopGracefully() throws Exception {
        Message firstMessage = createMessage("First message", 1);

        when(reciever.getLatestMessage())
                .thenReturn(firstMessage)
                .thenReturn(null);

        appStartupRunner.run();

        verify(reciever, times(2)).getLatestMessage();
    }
}

