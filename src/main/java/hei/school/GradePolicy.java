package hei.school;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public final class GradePolicy {
    private GradePolicy() {}

    public static long daysLate(LocalDate deadline, LocalDateTime submittedAt) {
        return Math.max(0, ChronoUnit.DAYS.between(deadline, submittedAt.toLocalDate()));
    }

    public static long penaltyPercent(long daysLate) {
        return Math.min(daysLate * 10, 50);
    }

    public static BigDecimal finalGrade(BigDecimal raw, BigDecimal max, long daysLate) {
        long factor = 100 - penaltyPercent(daysLate);
        return raw.multiply(new BigDecimal(20 * factor))
                .divide(max.multiply(new BigDecimal(100)), 1, RoundingMode.HALF_UP);
    }
}