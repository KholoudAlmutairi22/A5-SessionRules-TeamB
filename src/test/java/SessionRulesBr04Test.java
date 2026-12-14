import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;


class SessionRulesBr04Test {

  @Test
 void startLessThanTwoHoursAway_shouldThrowTooLate() {
      SessionRules rules = new SessionRules();

        LocalDateTime now = LocalDateTime.of(2026, 12, 12, 10, 0);
        LocalDateTime start = now.plusMinutes(119);

        RuleViolationException exception = assertThrows(RuleViolationException.class, () -> 
            rules.checkNotice(now, start)
  ); assertEquals("TOO_LATE",exception.getCode());
}

    @Test
void startExactlyTwoHoursAway_shouldPass() {
        SessionRules rules = new SessionRules();

        LocalDateTime now = LocalDateTime.of(2026, 12, 12, 10, 0);
        LocalDateTime start = now.plusHours(2);

        assertDoesNotThrow(() -> {
            rules.checkNotice(now, start);
        });
    }
    @Test
    void noticeOf3h_isAccept() {
        SessionRules rules = new SessionRules();

        LocalDateTime now = LocalDateTime.of(2026, 12, 12, 10, 0);
        LocalDateTime start = now.plusHours(3);

        assertDoesNotThrow(() -> {
            rules.checkNotice(now, start);
        });
    }
    @Test
    void startInThePast_isTooLate() {
        SessionRules rules = new SessionRules();

        LocalDateTime now = LocalDateTime.of(2026, 12, 12, 10, 0);
        LocalDateTime start = now.plusHours(1);

        RuleViolationException exception = assertThrows(RuleViolationException.class, () -> 
        rules.checkNotice(now, start)
); assertEquals("TOO_LATE",exception.getCode());
    }
}
