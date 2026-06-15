package com.catering.finance;

import com.catering.finance.model.dto.InvoiceResponseDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

public class EmailTemplates {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd.MM.yyyy.", Locale.forLanguageTag("bs"));
    private static final ObjectMapper mapper = new ObjectMapper();

    public static String invoiceEmail(InvoiceResponseDTO invoice, String frontendBaseUrl) {
        String eventName = invoice.getEventName() != null && !invoice.getEventName().isBlank()
                ? invoice.getEventName() : "N/A";
        String dueDate = invoice.getPaymentDue() != null
                ? invoice.getPaymentDue().format(DATE_FMT) : "N/A";
        String issueDate = invoice.getIssueDate() != null
                ? invoice.getIssueDate().format(DATE_FMT) : "N/A";
        String amount = invoice.getAmount() != null ? String.format("%.2f", invoice.getAmount()) : "0.00";
        String eventDate = formatEventDate(invoice.getEventDate());
        String eventLocation = invoice.getEventLocation() != null && !invoice.getEventLocation().isBlank()
                ? invoice.getEventLocation() : "N/A";
        String guestCount = invoice.getGuestCount() != null ? String.valueOf(invoice.getGuestCount()) : "N/A";
        String pricePerGuest = invoice.getPricePerGuest() != null
                ? String.format("%.2f KM", invoice.getPricePerGuest()) : "N/A";
        String menuTotal = invoice.getMenuTotal() != null
                ? String.format("%.2f KM", invoice.getMenuTotal()) : "0.00 KM";
        String baseTotal = invoice.getGuestCount() != null && invoice.getPricePerGuest() != null
                ? String.format("%.2f KM", invoice.getGuestCount() * invoice.getPricePerGuest()) : "0.00 KM";
        String menuItemsJson = invoice.getMenuItems() != null ? invoice.getMenuItems() : "";
        String loyaltyPoints = invoice.getLoyaltyPoints() != null ? String.valueOf(invoice.getLoyaltyPoints()) : "0";
        Integer discountPct = invoice.getLoyaltyDiscountPercent() != null ? invoice.getLoyaltyDiscountPercent() : 0;
        String discountAmount = invoice.getLoyaltyDiscountAmount() != null
                ? String.format("%.2f KM", invoice.getLoyaltyDiscountAmount()) : null;
        String subtotal = invoice.getSubtotalBeforeDiscount() != null
                ? String.format("%.2f KM", invoice.getSubtotalBeforeDiscount()) : "0.00 KM";

        // Build menu items HTML rows
        StringBuilder menuRows = new StringBuilder();
        if (!menuItemsJson.isEmpty()) {
            menuRows.append("<tr><td colspan=\"2\" style=\"color:white;font-size:13px;padding:8px 0;border-top:1px solid #2a2a2a;\"><strong>Stavke menija:</strong></td></tr>");
            try {
                JsonNode items = mapper.readTree(menuItemsJson);
                for (JsonNode item : items) {
                    String name = item.has("name") ? item.get("name").asText() : "—";
                    double price = item.has("total") ? item.get("total").asDouble()
                            : (item.has("price") ? item.get("price").asDouble() : 0);
                    int qty = item.has("quantity") ? item.get("quantity").asInt() : 1;
                    menuRows.append("<tr><td style=\"color:#888;font-size:12px;padding:4px 0 4px 16px;\">")
                            .append(name);
                    if (qty > 1) menuRows.append(" ×").append(qty);
                    menuRows.append("</td><td style=\"color:white;font-size:12px;text-align:right;padding:4px 0;\">")
                            .append(String.format("%.2f KM", price))
                            .append("</td></tr>");
                }
            } catch (Exception e) {
                menuRows.append("<tr><td colspan=\"2\" style=\"color:#888;font-size:12px;padding:4px 16px;\">")
                        .append(escapeHtml(menuItemsJson)).append("</td></tr>");
            }
        }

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
                "<td style=\"color:white;font-weight:600;font-size:14px;text-align:right;padding:10px 0;\">" +
                (invoice.getInvoiceNumber() != null ? invoice.getInvoiceNumber() : "N/A") +
                "</td>" +
                "</tr>" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:10px 0;\">Datum izdavanja:</td>" +
                "<td style=\"color:white;font-weight:600;font-size:14px;text-align:right;padding:10px 0;\">" +
                issueDate +
                "</td>" +
                "</tr>" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:10px 0;\">Događaj:</td>" +
                "<td style=\"color:white;font-weight:600;font-size:14px;text-align:right;padding:10px 0;\">" +
                eventName +
                "</td>" +
                "</tr>" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:10px 0;\">Datum održavanja:</td>" +
                "<td style=\"color:white;font-weight:600;font-size:14px;text-align:right;padding:10px 0;\">" +
                eventDate +
                "</td>" +
                "</tr>" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:10px 0;\">Lokacija:</td>" +
                "<td style=\"color:white;font-weight:600;font-size:14px;text-align:right;padding:10px 0;\">" +
                eventLocation +
                "</td>" +
                "</tr>" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:10px 0;\">Broj gostiju:</td>" +
                "<td style=\"color:white;font-weight:600;font-size:14px;text-align:right;padding:10px 0;\">" +
                guestCount +
                "</td>" +
                "</tr>" +

                "<tr><td colspan=\"2\" style=\"padding:8px 0;border-top:1px solid #2a2a2a;\"></td></tr>" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:8px 0;\">Cijena po gostu:</td>" +
                "<td style=\"color:white;font-size:14px;text-align:right;padding:8px 0;\">" +
                pricePerGuest +
                "</td>" +
                "</tr>" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:8px 0;\">Osnovica (" + guestCount + " × " + pricePerGuest + "):</td>" +
                "<td style=\"color:white;font-size:14px;text-align:right;padding:8px 0;\">" +
                baseTotal +
                "</td>" +
                "</tr>" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:8px 0;\">Cijena menija:</td>" +
                "<td style=\"color:white;font-size:14px;text-align:right;padding:8px 0;\">" +
                menuTotal +
                "</td>" +
                "</tr>" +

                menuRows.toString() +

                (discountPct > 0 && discountAmount != null ?
                "<tr><td colspan=\"2\" style=\"padding:8px 0;border-top:1px solid #2a2a2a;\"></td></tr>" +
                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:8px 0;\">Međuzbir:</td>" +
                "<td style=\"color:white;font-size:14px;text-align:right;padding:8px 0;\">" +
                subtotal +
                "</td>" +
                "</tr>" +
                "<tr>" +
                "<td style=\"color:#22c55e;font-size:14px;padding:8px 0;\">Loyalty popust (" + discountPct + "%):</td>" +
                "<td style=\"color:#22c55e;font-size:14px;text-align:right;padding:8px 0;\">" +
                "−" + discountAmount +
                "</td>" +
                "</tr>"
                : "") +

                "<tr><td colspan=\"2\" style=\"padding:8px 0;border-top:1px solid #2a2a2a;\"></td></tr>" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:10px 0;\">Rok plaćanja:</td>" +
                "<td style=\"color:white;font-weight:600;font-size:14px;text-align:right;padding:10px 0;\">" +
                dueDate +
                "</td>" +
                "</tr>" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:10px 0;\">Ukupan iznos:</td>" +
                "<td style=\"color:#f97316;font-weight:700;font-size:18px;text-align:right;padding:10px 0;\">" +
                amount + " KM" +
                "</td>" +
                "</tr>" +

                "<tr>" +
                "<td style=\"color:#888;font-size:14px;padding:10px 0;\">Lojalnost poeni:</td>" +
                "<td style=\"color:#f97316;font-weight:600;font-size:14px;text-align:right;padding:10px 0;\">" +
                "+" + loyaltyPoints + " poena" +
                "</td>" +
                "</tr>" +

                "</table>" +

                "</div>" +

                "<div style=\"text-align:center;margin-bottom:28px;\">" +
                "<a href=\"" + frontendBaseUrl + "\" style=\"display:inline-block;background:#f97316;color:white;font-weight:700;font-size:15px;padding:14px 36px;border-radius:8px;text-decoration:none;\">" +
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

    private static String formatEventDate(String raw) {
        if (raw == null || raw.isBlank()) return "N/A";
        try {
            // Try parsing ISO datetime: "2026-06-15T00:00:00"
            if (raw.contains("T")) {
                LocalDate date = LocalDate.parse(raw.substring(0, 10));
                return date.format(DATE_FMT);
            }
            // Try "2026-06-15"
            LocalDate date = LocalDate.parse(raw);
            return date.format(DATE_FMT);
        } catch (DateTimeParseException e) {
            return raw; // fallback: return as-is
        }
    }

    private static String escapeHtml(String input) {
        if (input == null) return "";
        return input
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}