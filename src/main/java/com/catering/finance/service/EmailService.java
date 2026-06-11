package com.catering.finance.service;

import com.catering.finance.EmailTemplates;
import com.catering.finance.model.dto.InvoiceResponseDTO;
import org.springframework.mail.javamail.MimeMessageHelper;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendInvoice(String to, InvoiceResponseDTO invoice) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject("Faktura " + invoice.getInvoiceNumber());
            helper.setText(EmailTemplates.invoiceEmail(invoice), true);
            //helper.setText("hejhej");
            mailSender.send(message);
        } catch (Exception e) {
            throw new RuntimeException("Greška pri slanju emaila", e);
        }
    }
}