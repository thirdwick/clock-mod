package com.thirdwick.clock.hud;

import com.thirdwick.clock.config.ClockConfig;
import com.thirdwick.clock.timer.ClockController;
import com.thirdwick.clock.util.DurationFormat;

public final class ReminderHud extends ClockTextHud {
    private final int reminderIndex;

    public ReminderHud(int reminderIndex) {
        super("Reminder " + reminderIndex, reminderIndex == 1, 12, 78 + (reminderIndex - 1) * 22);
        this.reminderIndex = reminderIndex;
    }

    public boolean isReminderActive() {
        return isEnabled();
    }

    public void setHudEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public String getText(boolean example) {
        if (example) {
            return "in 30m - Take a short break";
        }
        if (!ClockConfig.reminderEnabled(reminderIndex)) {
            return "Off";
        }
        String message = ClockConfig.reminderMessage(reminderIndex);
        long remaining = ClockController.INSTANCE.getNanosUntilReminder(reminderIndex);
        if (!ClockController.INSTANCE.isInSession()) {
            remaining = ClockConfig.reminderIntervalMinutes(reminderIndex) * 60_000_000_000L;
        }
        return "in " + DurationFormat.formatHoursMinutes(remaining / 1_000_000L) + " - "
                + (message == null || message.trim().isEmpty() ? "Reminder" : message.trim());
    }
}
