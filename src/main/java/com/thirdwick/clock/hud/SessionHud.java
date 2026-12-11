package com.thirdwick.clock.hud;

import com.thirdwick.clock.config.ClockConfig;
import com.thirdwick.clock.timer.ClockController;
import com.thirdwick.clock.util.DurationFormat;

public final class SessionHud extends ClockTextHud {
    public SessionHud() {
        super("Session playtime", true, 12, 34);
    }

    @Override
    public String getText(boolean example) {
        if (example) {
            return "01:23:45";
        }
        if (!ClockController.INSTANCE.isInSession()) {
            return "Waiting for world";
        }
        return DurationFormat.formatClock(ClockController.INSTANCE.getSessionElapsedNanos() / 1_000_000L);
    }
}
