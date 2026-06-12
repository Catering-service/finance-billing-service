package com.catering.finance;

import com.catering.finance.model.dto.InvoiceResponseDTO;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class EmailTemplates {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd.MM.yyyy.", Locale.forLanguageTag("bs"));

    public static String invoiceEmail(InvoiceResponseDTO invoice) {
        String eventName = invoice.getEventName() != null && !invoice.getEventName().isBlank()
                ? invoice.getEventName() : "N/A";
        String dueDate = invoice.getPaymentDue() != null
                ? invoice.getPaymentDue().format(DATE_FMT) : "N/A";
        String amount = invoice.getAmount() != null ? invoice.getAmount().toString() : "0";

        return "<html>" +
                "<body style=\"margin:0;padding:0;background-color:#0a0a0a;font-family:'Segoe UI',Arial,sans-serif;\">" +
                "<div style=\"max-width:600px;margin:40px auto;padding:0 16px;\">" +

                "<div style=\"text-align:center;padding:32px 0 24px;\">" +
                "<div style=\"display:inline-block;background:#f97316;border-radius:12px;padding:10px 14px;margin-bottom:16px;\">" +
                "<span style=\"color:white;font-size:22px;\">&#127869;</span>" +
                "</div>" +
                "<div>" +
                "<span style=\"color:white;font-size:20px;font-weight:700;\">Elite Events</span>" +
                "<span style=\"color:#f97316;font-size:20px;font-weight:700;\"> &amp; Catering</span>" +
                "</div>" +
                "</div>" +

                "<div style=\"background:#1a1a1a;border-radius:16px;padding:36px;border:1px solid #2a2a2a;\">" +

                "<div style=\"border-left:3px solid #f97316;padding-left:16px;margin-bottom:28px;\">" +
                "<h2 style=\"margin:0 0 6px;color:white;font-size:22px;font-weight:700;\">Faktura kreirana</h2>" +
                "<p style=\"margin:0;color:#888;font-size:14px;\">Poštovani, u nastavku su detalji vaše fakture.</p>" +
                "</div>" +

                "<div style=\"background:#111;border-radius:12px;padding:24px;margin-bottom:28px;\">" +

                "<table width=\"100%\" style=\"border-collapse:collapse;\">" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:10px 0;\">Broj fakture:</td>" +
                "<td style=\"color:white;font-weight:600;font-size:14px;text-align:center;padding:10px 0;\">" +
                (invoice.getInvoiceNumber() != null ? invoice.getInvoiceNumber() : "N/A") +
                "</td>" +
                "</tr>" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:10px 0;\">Događaj:</td>" +
                "<td style=\"color:white;font-weight:600;font-size:14px;text-align:center;padding:10px 0;\">" +
                eventName +
                "</td>" +
                "</tr>" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:10px 0;\">Rok plaćanja:</td>" +
                "<td style=\"color:white;font-weight:600;font-size:14px;text-align:center;padding:10px 0;\">" +
                dueDate +
                "</td>" +
                "</tr>" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:10px 0;\">Ukupan iznos:</td>" +
                "<td style=\"color:#f97316;font-weight:600;font-size:15px;text-align:center;padding:10px 0;\">" +
                amount + " KM" +
                "</td>" +
                "</tr>" +

                "</table>" +

                "</div>" +

                "<div style=\"text-align:center;margin-bottom:28px;\">" +
                "<a href=\"http://localhost:5173\" style=\"display:inline-block;background:#f97316;color:white;font-weight:700;font-size:15px;padding:14px 36px;border-radius:8px;text-decoration:none;\">" +
                "Pogledajte fakturu" +
                "</a>" +
                "</div>" +

                "<p style=\"margin:0;color:#555;font-size:14px;text-align:center;\">" +
                "Hvala što koristite naše usluge. Za pitanja kontaktirajte nas.<br>" +
                "<span style=\"color:#f97316;\">Elite Events &amp; Catering</span> &mdash; Sarajevo, BiH" +
                "</p>" +

                "</div>" +

                "<p style=\"text-align:center;color:#333;font-size:12px;margin:20px 20px 40px;\">" +
                "&copy; 2026 Elite Events &amp; Catering. Sva prava zadržana." +
                "</p>" +

                "</div>" +
                "</body>" +
                "</html>";
    }
}