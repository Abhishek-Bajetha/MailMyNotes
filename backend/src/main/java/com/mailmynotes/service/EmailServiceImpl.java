package com.mailmynotes.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String senderEmail;

    @Override
    public void sendEmail(String to, String notes, String url, List<MultipartFile> files) throws Exception {
        MimeMessage message = javaMailSender.createMimeMessage();
        // multipart mode for attachments
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setFrom(senderEmail);
        helper.setTo(to);

        String subject = "MailMyNotes: Note from "
                + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        helper.setSubject(subject);

        StringBuilder body = new StringBuilder();
        body.append("<h3>New Note</h3>");
        body.append("<p><strong>URL:</strong> <a href='").append(url).append("'>").append(url).append("</a></p>");
        body.append("<p><strong>Note:</strong><br/>").append(notes.replace("\n", "<br/>")).append("</p>");

        if (files != null && !files.isEmpty()) {
            body.append("<p><em>").append(files.size()).append(" attachment(s) included.</em></p>");
        }

        helper.setText(body.toString(), true);

        if (files != null) {
            for (MultipartFile file : files) {
                if (!file.isEmpty()) {
                    helper.addAttachment(file.getOriginalFilename(), file);
                }
            }
        }

        javaMailSender.send(message);
    }
}
