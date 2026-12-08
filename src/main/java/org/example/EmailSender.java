package org.example;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.AddressException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

/** Sends email through an SMTP server using JakartaMail */
public class EmailSender {

    /** Creates a session using the server and port entered in the GUI. */
    public static void sendMessage(EmailEntry entry, String server, int port)
            throws MessagingException {
        boolean useAuthentication = !entry.getUserName().isBlank();
        Properties properties = createSmtpProperties(server, port, useAuthentication);

        Session session;
        if (useAuthentication) {
            session = Session.getInstance(properties, new Authenticator() {
                /** Supplies the credentials entered by the user. */
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(
                            entry.getUserName(), entry.getPassword());
                }
            });
        } else {
            session = Session.getInstance(properties);
        }

        sendMessage(entry, session);
    }

    /** Builds and sends the message using the supplied session. */
    public static void sendMessage(EmailEntry entry, Session session)
            throws MessagingException {
        String from = entry.getEmailFrom().strip();
        if (from.isEmpty()) {
            from = entry.getUserName().strip();
        }
        if (from.isEmpty()) {
            throw new AddressException("Enter a From address when sending without login.");
        }

        InternetAddress sender = new InternetAddress(from);
        sender.validate();

        InternetAddress[] recipients = InternetAddress.parse(entry.getEmailTo());
        if (recipients.length == 0) {
            throw new AddressException("Enter at least one recipient.");
        }
        for (InternetAddress recipient : recipients) {
            recipient.validate();
        }

        MimeMessage message = new MimeMessage(session);
        message.setFrom(sender);
        message.setRecipients(Message.RecipientType.TO, recipients);
        message.setSubject(entry.getSubject(), "UTF-8");
        message.setText(entry.getMessage(), "UTF-8");
        Transport.send(message);
    }

    /** Configures the SMTP connection, authentication, TLS, and timeouts. */
    private static Properties createSmtpProperties(
            String server, int port, boolean useAuthentication) {
        Properties properties = new Properties();
        properties.setProperty("mail.smtp.host", server);
        properties.setProperty("mail.smtp.port", Integer.toString(port));
        properties.setProperty("mail.smtp.auth", Boolean.toString(useAuthentication));

        if (port == 465) {
            properties.setProperty("mail.smtp.ssl.enable", "true");
        } else if (port == 587) {
            properties.setProperty("mail.smtp.starttls.enable", "true");
            properties.setProperty("mail.smtp.starttls.required", "true");
        }

        properties.setProperty("mail.smtp.connectiontimeout", "10000");
        properties.setProperty("mail.smtp.timeout", "10000");
        properties.setProperty("mail.smtp.writetimeout", "10000");
        return properties;
    }
}