
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SessionDurationTest {

    @Test
    void durationBelowMinimum() {
        SessionRules rules = new SessionRules();

        assertThrows(RuleViolationException.class,
            () -> rules.validateDuration(29));
    }
    @Test
    void durationAtMinimum() {
        SessionRules rules = new SessionRules();

        assertDoesNotThrow(
            () -> rules.validateDuration(30));
    }
    @Test
    void durationAtMaximum() {
        SessionRules rules = new SessionRules();

        assertDoesNotThrow(
            () -> rules.validateDuration(120));
    }
    @Test
    void durationAboveMaximum() {
        SessionRules rules = new SessionRules();

        assertThrows(RuleViolationException.class,
            () -> rules.validateDuration(121));
    }
}