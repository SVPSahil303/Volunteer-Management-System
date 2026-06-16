package com.sahil.volunteer_management_system.service;

import java.io.File;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendCertificate(

            String toEmail,

            String volunteerName,

            String pdfPath)

            throws Exception {

        MimeMessage message =
                mailSender.createMimeMessage();

        MimeMessageHelper helper =
                new MimeMessageHelper(
                        message,
                        true);

        helper.setTo(toEmail);

        helper.setSubject(
                "Volunteer Certificate - NayePankh Foundation");

        helper.setText(

                "Dear " + volunteerName + ",\n\n"

                        + "Congratulations!\n\n"

                        + "You have successfully completed "
                        + "the required volunteer participation.\n\n"

                        + "Please find your certificate attached.\n\n"

                        + "Regards,\n"
                        + "NayePankh Foundation");

        helper.addAttachment(

                "Certificate.pdf",

                new File(pdfPath));

        mailSender.send(message);
    }
}