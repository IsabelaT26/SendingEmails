import com.icegreen.greenmail.junit5.GreenMailExtension;
import com.icegreen.greenmail.util.ServerSetupTest;
import jakarta.mail.Session;
import jakarta.mail.internet.MimeMessage;
import org.example.EmailEntry;
import org.example.EmailSender;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

//this test was created by AI, however the program was also tested manually.

class EmailSenderTest {

    @RegisterExtension
    static final GreenMailExtension greenMail =
            new GreenMailExtension(ServerSetupTest.SMTP.dynamicPort());

    @Test
    void sendsEmailWithExpectedRecipientSubjectAndBody() throws Exception {
        Properties smtp = new Properties();
        smtp.setProperty("mail.smtp.host", "127.0.0.1");
        smtp.setProperty("mail.smtp.port", Integer.toString(greenMail.getSmtp().getPort()));
        Session session = Session.getInstance(smtp);

        EmailEntry entry = new EmailEntry(
                "test-user", "unused",
                "sender@example.test", "recipient@example.test",
                "Hello", "This is a test email");

        EmailSender.sendMessage(entry, session);

        assertTrue(greenMail.waitForIncomingEmail(5_000, 1),
                "GreenMail did not receive an email within 5 seconds");

        MimeMessage[] received = greenMail.getReceivedMessages();
        assertEquals(1, received.length);
        assertEquals(entry.getEmailTo(), received[0].getAllRecipients()[0].toString());
        assertEquals(entry.getSubject(), received[0].getSubject());
        assertEquals(entry.getMessage(), received[0].getContent().toString().stripTrailing());
    }
}
