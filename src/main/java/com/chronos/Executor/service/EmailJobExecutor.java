package com.chronos.Executor.service;

import com.chronos.Executor.entity.EmailPayload;
import com.chronos.Executor.entity.Job;
import com.chronos.Executor.entity.Payload;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailJobExecutor {

    private final JavaMailSender mailSender;

    public EmailJobExecutor(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void execute(Job job) {

        EmailPayload payload = (EmailPayload) job.getPayload();

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(payload.getToEmail());

        message.setSubject(payload.getSubject());

        message.setText(payload.getBody());

        mailSender.send(message);

        System.out.println("Email sent");
    }
}
