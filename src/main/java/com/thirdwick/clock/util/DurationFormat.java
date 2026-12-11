package com.thirdwick.clock.util;

public final class DurationFormat {
    private DurationFormat() {
    }

    public static String formatClock(long elapsedMillis) {
        long totalSeconds = Math.max(0L, elapsedMillis) / 1_000L;
        long hours = totalSeconds / 3_600L;
        long minutes = (totalSeconds % 3_600L) / 60L;
        long seconds = totalSeconds % 60L;
        return twoDigits(hours) + ":" + twoDigits(minutes) + ":" + twoDigits(seconds);
    }

    public static String formatHoursMinutes(long elapsedMillis) {
        long totalMinutes = Math.max(0L, elapsedMillis) / 60_000L;
        long hours = totalMinutes / 60L;
        long minutes = totalMinutes % 60L;
        if (hours == 0L) {
            return minutes + "m";
        }
        return hours + "h " + twoDigits(minutes) + "m";
    }

    private static String twoDigits(long value) {
        return value < 10L ? "0" + value : String.valueOf(value);
    }
}
