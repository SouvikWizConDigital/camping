package com.wiz.camping.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

@Configuration
public class MailSenderConfig {

    @Value("${app.mail.host}")
    private String emailHost;

    @Value("${app.mail.port}")
    private String emailPort;

    @Value("${app.mail.sender}")
    private String emailSender;

    @Value("${app.mail.password}")
    private String emailSenderPassword;

    @Bean("JavaMailSenderConfig")
    public JavaMailSender JavaMailSenderConfig() {

        JavaMailSenderImpl sender = new JavaMailSenderImpl();
        sender.setHost(emailHost);
        sender.setPort(Integer.parseInt(emailPort));
        sender.setUsername(emailSender);
        sender.setPassword(emailSenderPassword);

        Properties props = sender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        return sender;
    }

}
