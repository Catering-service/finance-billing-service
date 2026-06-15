package com.catering.finance.service;

import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class EmailService {

    private static final DateTimeFormatter DATE_FMT =
            DateTimeFormatter.ofPattern("dd.MM.yyyy.", Locale.forLanguageTag("bs"));
    private static final ObjectMapper mapper = new ObjectMapper();

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    public EmailService(JavaMailSender mailSender, TemplateEngine templateEngine) {
        this.mailSender = mailSender;
        this.templateEngine = templateEngine;
    }

    public void sendInvoice(String to, InvoiceResponseDTO invoice) {
        String eventName = invoice.getEventName() != null && !invoice.getEventName().isBlank()
                ? invoice.getEventName() : "N/A";
        String dueDate = invoice.getPaymentDue() != null
                ? invoice.getPaymentDue().format(DATE_FMT) : "N/A";
        String issueDate = invoice.getIssueDate() != null
                ? invoice.getIssueDate().format(DATE_FMT) : "N/A";
        String amount = invoice.getAmount() != null
                ? String.format("%.2f", invoice.getAmount()) : "0.00";
        String eventDate = formatEventDate(invoice.getEventDate());
        String eventLocation = invoice.getEventLocation() != null && !invoice.getEventLocation().isBlank()
                ? invoice.getEventLocation() : "N/A";
        String guestCount = invoice.getGuestCount() != null
                ? String.valueOf(invoice.getGuestCount()) : "N/A";
        String pricePerGuest = invoice.getPricePerGuest() != null
                ? String.format("%.2f KM", invoice.getPricePerGuest()) : "N/A";
        String menuTotal = invoice.getMenuTotal() != null
                ? String.format("%.2f KM", invoice.getMenuTotal()) : "0.00 KM";
        String baseTotal = invoice.getGuestCount() != null && invoice.getPricePerGuest() != null
                ? String.format("%.2f KM", invoice.getGuestCount() * invoice.getPricePerGuest()) : "0.00 KM";
        String baseTotalLabel = "Osnovica (" + guestCount + " × " + pricePerGuest + "):";
        String loyaltyPoints = invoice.getLoyaltyPoints() != null
                ? String.valueOf(invoice.getLoyaltyPoints()) : "0";
        Integer discountPct = invoice.getLoyaltyDiscountPercent() != null
                ? invoice.getLoyaltyDiscountPercent() : 0;
        String discountAmount = invoice.getLoyaltyDiscountAmount() != null
                ? String.format("%.2f KM", invoice.getLoyaltyDiscountAmount()) : null;
        String subtotal = invoice.getSubtotalBeforeDiscount() != null
                ? String.format("%.2f KM", invoice.getSubtotalBeforeDiscount()) : "0.00 KM";
        boolean hasDiscount = discountPct > 0 && discountAmount != null;
        String discountLabel = hasDiscount ? "Loyalty popust (" + discountPct + "%):" : "";

        // Parse menu items
        List<Map<String, Object>> menuItems = new ArrayList<>();
        String menuItemsJson = invoice.getMenuItems() != null ? invoice.getMenuItems() : "";
        if (!menuItemsJson.isEmpty()) {
            try {
                JsonNode items = mapper.readTree(menuItemsJson);
                for (JsonNode item : items) {
                    String name = item.has("name") ? item.get("name").asText() : "-";
                    double price = item.has("total") ? item.get("total").asDouble()
                            : (item.has("price") ? item.get("price").asDouble() : 0);
                    int qty = item.has("quantity") ? item.get("quantity").asInt() : 1;
                    menuItems.add(Map.of(
                            "name", name,
                            "quantity", qty,
                            "totalFormatted", String.format("%.2f KM", price)
                    ));
                }
            } catch (Exception ignored) {}
        }

        Context context = new Context();
        context.setVariable("invoiceNumber", invoice.getInvoiceNumber() != null ? invoice.getInvoiceNumber() : "N/A");
        context.setVariable("issueDate", issueDate);
        context.setVariable("eventName", eventName);
        context.setVariable("eventDate", eventDate);
        context.setVariable("eventLocation", eventLocation);
        context.setVariable("guestCount", guestCount);
        context.setVariable("pricePerGuest", pricePerGuest);
        context.setVariable("baseTotalLabel", baseTotalLabel);
        context.setVariable("baseTotal", baseTotal);
        context.setVariable("menuTotal", menuTotal);
        context.setVariable("menuItems", menuItems);
        context.setVariable("hasDiscount", hasDiscount);
        context.setVariable("subtotal", subtotal);
        context.setVariable("discountLabel", discountLabel);
        context.setVariable("discountAmount", discountAmount);
        context.setVariable("dueDate", dueDate);
        context.setVariable("amount", amount);
        context.setVariable("loyaltyPoints", loyaltyPoints);

        String htmlBody = templateEngine.process("invoice", context);

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject("Faktura " + invoice.getInvoiceNumber());
            helper.setText(htmlBody, true);

            helper.addInline("logo", new ClassPathResource("email/logo.png"));

            mailSender.send(message);
        } catch (Exception e) {
            throw new RuntimeException("Greška pri slanju emaila", e);
        }
    }

    private String formatEventDate(String raw) {
        if (raw == null || raw.isBlank()) return "N/A";
        try {
            if (raw.contains("T")) {
                LocalDate date = LocalDate.parse(raw.substring(0, 10));
                return date.format(DATE_FMT);
            }
            return LocalDate.parse(raw).format(DATE_FMT);
        } catch (DateTimeParseException e) {
            return raw;
        }
    }
}