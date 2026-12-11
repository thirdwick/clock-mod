package com.thirdwick.clock.hud;

import com.thirdwick.clock.timer.ClockController;
import com.thirdwick.clock.util.DurationFormat;

public final class CountdownHud extends ClockTextHud {
    public CountdownHud() {
        super("Countdown", false, 12, 210);
    }

    public void setHudEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public String getText(boolean example) {
        if (example) {
            return "24:59";
        }
        if (ClockController.INSTANCE.isCountdownComplete()) {
            return "Finished";
        }
        if (!ClockController.INSTANCE.hasCountdownStarted()) {
            return "Ready";
        }
        long remaining = ClockController.INSTANCE.getCountdownRemainingNanos();
        String time = DurationFormat.formatClock(remaining / 1_000_000L);
        return ClockController.INSTANCE.isCountdownRunning() ? time : "Paused " + time;
    }
}
