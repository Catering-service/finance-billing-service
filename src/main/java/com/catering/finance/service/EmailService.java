package com.catering.finance.service;

import com.catering.finance.model.dto.InvoiceResponseDTO;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendInvoice(String to, InvoiceResponseDTO invoice) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Faktura " + invoice.getInvoiceNumber());
        message.setText("U prilogu je vaša faktura broj: " + invoice.getInvoiceNumber() +
                "\nIznos: " + invoice.getAmount() +
                "\nRok plaćanja: " + invoice.getPaymentDue());
        mailSender.send(message);
    }
}