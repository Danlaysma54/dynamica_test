package book.dynamica.util;

import java.time.Instant;

public final class TimeUtil {

    public static long startServiceTDimeCalculation() {
        return Instant.now().toEpochMilli();
    }

    public static long endServiceTimeCalculation(long start) {
        return Instant.now().toEpochMilli() - start;
    }
}
