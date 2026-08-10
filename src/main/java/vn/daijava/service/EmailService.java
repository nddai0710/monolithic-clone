package vn.daijava.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender javaMailSender;

    @Async
    public void sendSimpleMail(String to, String subject, String text) {
        try {
            System.out.println("Sending email..." + to + " to thread " + Thread.currentThread().getName());

            SimpleMailMessage message = new SimpleMailMessage();

            message.setFrom("ndangdai1412@gmail.com");

            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);

            javaMailSender.send(message);

            System.out.println("Email sent successfully");
        }catch (Exception e) {
            System.err.println("Email sent failed: " + e.getMessage());
        }
    }
}
