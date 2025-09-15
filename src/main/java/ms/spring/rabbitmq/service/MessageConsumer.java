package ms.spring.rabbitmq.service;

import ms.spring.rabbitmq.model.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class MessageConsumer {

    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void consumeMessage(Message message) {
        System.out.println("Received message: " + message);
        processPortfolioMessage(message);
    }

    private void processPortfolioMessage(Message message) {
        System.out.println("Processing portfolio message from: " + message.getSender());
        System.out.println("Project: " + message.getProject());
        System.out.println("Message: " + message.getMessage());
        System.out.println("Timestamp: " + message.getTimeStamp());
    }
}
