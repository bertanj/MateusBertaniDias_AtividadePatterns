package decorator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

class DecoratorTest {

    @Test
    void emailOnly() {
        assertEquals("Enviando EMAIL: Olá",
            capture(() -> new EmailNotifier().send("Olá")));
    }

    @Test
    void emailPlusSlack() {
        Notifier n = new SlackDecorator(new EmailNotifier());
        assertEquals(
            "Enviando EMAIL: Promoção\nEnviando SLACK: Promoção",
            capture(() -> n.send("Promoção")));
    }

    @Test
    void emailPlusSmsPlusSlackKeepsOrder() {
        Notifier n = new SlackDecorator(new SmsDecorator(new EmailNotifier()));
        assertEquals(
            "Enviando EMAIL: Sistema fora\nEnviando SMS: Sistema fora\nEnviando SLACK: Sistema fora",
            capture(() -> n.send("Sistema fora")));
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
        return buffer.toString().strip();
    }
}
