import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;

public class LateCancellationTest {

    @Test
    void cancellationBelowFourHours() {
        SessionRules rules = new SessionRules();

        LocalDateTime now = LocalDateTime.of(2026, 12, 13, 10, 0);
        LocalDateTime start = now.plusHours(3);

        assertTrue(rules.isLateCancellation(now, start));
    }
   /* @Test
    void cancellationAtFourHours() {
        SessionRules rules = new SessionRules();

        LocalDateTime now = LocalDateTime.of(2026, 12, 13, 10, 0);
        LocalDateTime start = now.plusHours(4);

        assertFalse(rules.isLateCancellation(now, start));
    }*/
    /*
    @Test
    void cancellationAboveFourHours() {
        SessionRules rules = new SessionRules();

        LocalDateTime now = LocalDateTime.of(2026, 12, 13, 10, 0);
        LocalDateTime start = now.plusHours(5);

        assertFalse(rules.isLateCancellation(now, start));
    }*/
}