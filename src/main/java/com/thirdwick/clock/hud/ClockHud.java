package com.thirdwick.clock.hud;

import com.thirdwick.clock.config.ClockConfig;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public final class ClockHud extends ClockTextHud {
    public ClockHud() {
        super("Clock", true, 12, 12);
    }

    @Override
    public String getText(boolean example) {
        if (example) {
            if (ClockConfig.clockFormat == 0) {
                return ClockConfig.showClockSeconds ? "12:34:56 PM" : "12:34 PM";
            }
            return ClockConfig.showClockSeconds ? "16:34:56" : "16:34";
        }
        String pattern;
        if (ClockConfig.clockFormat == 0) {
            pattern = ClockConfig.showClockSeconds ? "h:mm:ss a" : "h:mm a";
        } else {
            pattern = ClockConfig.showClockSeconds ? "HH:mm:ss" : "HH:mm";
        }
        return new SimpleDateFormat(pattern, Locale.getDefault()).format(new Date());
    }
}
