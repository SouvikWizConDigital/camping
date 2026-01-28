package com.wiz.camping.service.Impl;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
public class EmailServiceImpl {

    private final TemplateEngine templateEngine;
    private final JavaMailSender mailSender;

    @Value("${app.mail.sender}")
    private String emailSender;

    public EmailServiceImpl(TemplateEngine templateEngine, @Qualifier("JavaMailSenderConfig") JavaMailSender mailSender) {
        this.templateEngine = templateEngine;
        this.mailSender = mailSender;
    }

    @Async
    @SneakyThrows
    public void sendEmailWithHtmlTemplate(String to, String subject, String templateName, Context context) {
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, MimeMessageHelper.MULTIPART_MODE_MIXED,"UTF-8");
        try {
            helper.setTo(to);
            helper.setFrom(emailSender);
            helper.setSubject(subject);
            String htmlContent = templateEngine.process(templateName, context);
            helper.setText(htmlContent, true);
            mailSender.send(mimeMessage);
            System.out.println("DEBUG: Email sent successfully to " + to);
        }catch (MessagingException e) {
            System.err.println("ERROR: Failed to send email via thread: " + Thread.currentThread().getName());
            e.printStackTrace();
        }
    }

}
