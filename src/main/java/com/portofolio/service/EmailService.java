package com.portofolio.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendViewerAddedEmail(String toEmail, String viewerName, String password) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Welcome to Portifiko Management");
        
        message.setText(
            "Dear " + viewerName + ",\n\n" +
            "You have been successfully added as a viewer in Portifiko Management.\n\n" +
            "Here are your login details:\n" +
            "Email: " + toEmail + "\n" +
            "Password: " + password + "\n\n" +
            "Please keep this information secure. We recommend changing your password upon first login.\n\n" +
            "Best regards,\n" +
            "Portifiko Management Team"
        );
        
        message.setFrom("demysoftwaresolutions@gmail.com");
        mailSender.send(message);
    }
}
