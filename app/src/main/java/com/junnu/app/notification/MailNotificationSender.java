package com.junnu.app.notification;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.junnu.app.dto.NotificationRequest;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service("EMAIL")
public class MailNotificationSender implements NotificationInterface {
    @Autowired
    private JavaMailSender mailSender;
    

    public void sendNotification(NotificationRequest request) {

        try {
            MimeMessage mime =
                    mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(mime, true);

            helper.setFrom("junnubest@gmail.com");
            helper.setTo(request.getTarget());
            helper.setSubject(request.getSubject());
            helper.setText(request.getMessage());

            mailSender.send(mime);

        } catch (MessagingException ex) {

            throw new RuntimeException(
                    "Failed to send email",
                    ex
            );
        }
    }
}
