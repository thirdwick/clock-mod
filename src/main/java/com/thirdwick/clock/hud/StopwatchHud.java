package com.thirdwick.clock.hud;

import com.thirdwick.clock.timer.ClockController;
import com.thirdwick.clock.util.DurationFormat;

public final class StopwatchHud extends ClockTextHud {
    public StopwatchHud() {
        super("Stopwatch", false, 12, 188);
    }

    public void setHudEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public String getText(boolean example) {
        if (example) {
            return "00:01:23";
        }
        String elapsed = DurationFormat.formatClock(ClockController.INSTANCE.getStopwatchElapsedNanos() / 1_000_000L);
        if (!ClockController.INSTANCE.hasStopwatchStarted()) {
            return "Ready";
        }
        return ClockController.INSTANCE.isStopwatchRunning() ? elapsed : "Paused " + elapsed;
    }
}
