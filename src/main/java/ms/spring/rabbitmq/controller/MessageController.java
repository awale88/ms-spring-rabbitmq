package ms.spring.rabbitmq.controller;

import ms.spring.rabbitmq.model.Message;
import ms.spring.rabbitmq.service.MessageProducer;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageProducer messageProducer;

    public MessageController(MessageProducer messageProducer) {
        this.messageProducer = messageProducer;
    }

    @PostMapping("/send")
    public String sendMessage(@RequestBody Message message) {
        messageProducer.sendMessage(message);
        return "Message sent successfully!";
    }

    @GetMapping("/test")
    public String testMessage() {
        Message testMessage = new Message(
                "This is a test message from my project",
                "Messaging Application",
                "RabbitMQ Demonstration",
                LocalDateTime.now()
        );
        messageProducer.sendMessage(testMessage);
        return "Test message sent!";
    }
}