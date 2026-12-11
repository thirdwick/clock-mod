package com.thirdwick.clock.hud;

import com.thirdwick.clock.config.ClockConfig;
import com.thirdwick.clock.timer.ClockController;
import com.thirdwick.clock.util.DurationFormat;

public final class BreakHud extends ClockTextHud {
    public BreakHud() {
        super("Break reminder", true, 12, 56);
    }

    @Override
    public String getText(boolean example) {
        if (example) {
            return "in 2h 00m";
        }
        if (!ClockConfig.breakReminderEnabled()) {
            return "Off";
        }
        if (!ClockController.INSTANCE.isInSession()) {
            return "Waiting for world";
        }
        long remaining = ClockController.INSTANCE.getNanosUntilNextBreak();
        if (remaining <= 0L) {
            return "Take a break";
        }
        return "in " + DurationFormat.formatHoursMinutes(remaining / 1_000_000L);
    }

    public boolean isReminderActive() {
        return isEnabled();
    }
}
