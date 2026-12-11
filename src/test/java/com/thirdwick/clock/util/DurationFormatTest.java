package com.thirdwick.clock.util;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DurationFormatTest {
    @Test
    public void formatsClockDurationsBeyondAnHour() {
        assertEquals("00:00:00", DurationFormat.formatClock(0L));
        assertEquals("01:02:03", DurationFormat.formatClock(3_723_000L));
        assertEquals("27:00:00", DurationFormat.formatClock(97_200_000L));
    }

    @Test
    public void formatsHoursAndMinutesWithoutNegativeValues() {
        assertEquals("0m", DurationFormat.formatHoursMinutes(0L));
        assertEquals("59m", DurationFormat.formatHoursMinutes(3_599_999L));
        assertEquals("2h 03m", DurationFormat.formatHoursMinutes(7_380_000L));
        assertEquals("0m", DurationFormat.formatHoursMinutes(-1L));
    }
}
