package org.example;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class EmailSender {
    private static final String SERVER = "smtp.gmail.com";
    private static final int PORT = 587;


    public static void sendMessage(EmailEntry entry) throws MessagingException {
        sendMessage(entry, getEmailSession(entry));
    }

    public static void sendMessage(EmailEntry entry, Session session) throws MessagingException {
        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(entry.getEmailFrom()));
        message.setRecipients(
                Message.RecipientType.TO, InternetAddress.parse(entry.getEmailTo()));
        message.setSubject(entry.getSubject());
        message.setText(entry.getMessage());
        Transport.send(message);
    }


    private static Session getEmailSession(EmailEntry entry) {
        return Session.getInstance(getGmailProperties(), new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(entry.getUserName(), entry.getPassword());
            }
        });
    }

    private static Properties getGmailProperties() {
        Properties prop = new Properties();
        prop.put("mail.smtp.auth", "true");
        prop.put("mail.smtp.starttls.enable", "true");
        prop.put("mail.smtp.host", SERVER);
        prop.put("mail.smtp.port", PORT);
        prop.put("mail.smtp.ssl.trust", SERVER);
        prop.put("mail.smtp.connectiontimeout", "10000");
        prop.put("mail.smtp.timeout", "10000");
        prop.put("mail.smtp.writetimeout", "10000");
        return prop;
    }
}