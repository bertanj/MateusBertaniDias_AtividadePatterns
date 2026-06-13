package factory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

class FactoryTest {

    @Test
    void eachFactoryCreatesCorrectProduct() {
        assertInstanceOf(EmailNotification.class, new EmailNotificationFactory().createNotification());
        assertInstanceOf(SMSNotification.class, new SMSNotificationFactory().createNotification());
        assertInstanceOf(PushNotification.class, new PushNotificationFactory().createNotification());
    }

    @Test
    void serviceUsesFactoryToSend() {
        String out = capture(() ->
            new NotificationService(new EmailNotificationFactory()).notify("Bem-vindo ao sistema!"));
        assertEquals("EmailFactory enviando: \"Bem-vindo ao sistema!\"", out.strip());
    }

    private static String capture(Runnable r) {
        PrintStream original = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            r.run();
        } finally {
            System.setOut(original);
        }
        return buffer.toString();
    }
}
