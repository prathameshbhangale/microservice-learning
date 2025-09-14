package com.microservices.notification_service.service;

import org.example.dto.OrderPlaceEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final JavaMailSender emailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @KafkaListener(topics = "order-place-topic",groupId = "notification_service_group")
    public void listen(OrderPlaceEvent event){
        //send email

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(this.fromEmail);
        message.setTo(event.getEmail());
        message.setSubject("order conformation notification");
        message.setText("Hello " + event.getUsername() + ",\n\n" +
                "Your order with ID " + event.getId() + " has been placed successfully.\n\n" +
                "Thank you for shopping with us!\n\n" +
                "Best regards,\n" +
                "Your Company Name");
        emailSender.send(message);
        System.out.println("Notification sent to " + event.getEmail());
    }
}
