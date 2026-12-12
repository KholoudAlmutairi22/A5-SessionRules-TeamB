
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SessionDurationTest {

    @Test
    void durationBelowMinimum() {
        SessionRules rules = new SessionRules();

        assertThrows(RuleViolationException.class,
            () -> rules.validateDuration(29));
    }
}