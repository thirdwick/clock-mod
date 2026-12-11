package com.thirdwick.clock.config;

import cc.polyfrost.oneconfig.config.Config;
import cc.polyfrost.oneconfig.config.annotations.Button;
import cc.polyfrost.oneconfig.config.annotations.Dropdown;
import cc.polyfrost.oneconfig.config.annotations.HUD;
import cc.polyfrost.oneconfig.config.annotations.Number;
import cc.polyfrost.oneconfig.config.annotations.Switch;
import cc.polyfrost.oneconfig.config.annotations.Text;
import cc.polyfrost.oneconfig.config.data.Mod;
import cc.polyfrost.oneconfig.config.data.ModType;
import com.thirdwick.clock.ClockMod;
import com.thirdwick.clock.hud.BreakHud;
import com.thirdwick.clock.hud.ClockHud;
import com.thirdwick.clock.hud.CountdownHud;
import com.thirdwick.clock.hud.ReminderHud;
import com.thirdwick.clock.hud.SessionHud;
import com.thirdwick.clock.hud.StopwatchHud;
import com.thirdwick.clock.timer.ClockController;

public final class ClockConfig extends Config {
    private int configRevision;

    @Dropdown(name = "Clock format", options = { "12-hour", "24-hour" }, category = "Clock", subcategory = "Display")
    public static int clockFormat = 0;

    @Switch(name = "Show seconds", category = "Clock", subcategory = "Display")
    public static boolean showClockSeconds = true;

    @HUD(name = "Local clock", category = "Clock", subcategory = "Display")
    public ClockHud clockHud = new ClockHud();

    @HUD(name = "Stopwatch", category = "Stopwatch", subcategory = "Timer")
    public StopwatchHud stopwatchHud = new StopwatchHud();

    @Button(name = "Stopwatch", text = "Start / Pause", category = "Stopwatch", subcategory = "Timer")
    public Runnable toggleStopwatch = ClockController.INSTANCE::toggleStopwatch;

    @Button(name = "Stopwatch", text = "Reset", category = "Stopwatch", subcategory = "Timer")
    public Runnable resetStopwatch = ClockController.INSTANCE::resetStopwatch;

    @HUD(name = "Countdown", category = "Countdown", subcategory = "Timer")
    public CountdownHud countdownHud = new CountdownHud();

    @Number(name = "Countdown minutes", min = 0, max = 999, category = "Countdown", subcategory = "Timer")
    public static int countdownMinutes = 25;

    @Number(name = "Countdown seconds", min = 0, max = 59, category = "Countdown", subcategory = "Timer")
    public static int countdownSeconds = 0;

    @Button(name = "Countdown", text = "Start / Pause", category = "Countdown", subcategory = "Timer")
    public Runnable toggleCountdown = ClockController.INSTANCE::toggleCountdown;

    @Button(name = "Countdown", text = "Reset", category = "Countdown", subcategory = "Timer")
    public Runnable resetCountdown = ClockController.INSTANCE::resetCountdown;

    @Switch(name = "Play alert sounds", category = "Alerts", subcategory = "Notifications")
    public static boolean playAlertSounds = true;

    @HUD(name = "Session playtime", category = "Session", subcategory = "Playtime")
    public SessionHud sessionHud = new SessionHud();

    @Number(name = "Remind after (hours)", min = 1, max = 24, category = "Session", subcategory = "Break reminder")
    public static int breakReminderHours = 2;

    @HUD(name = "Break reminder", category = "Session", subcategory = "Break reminder")
    public BreakHud breakHud = new BreakHud();

    @Button(name = "Break reminder", text = "Restart reminder", category = "Session", subcategory = "Break reminder")
    public Runnable restartBreakReminder = ClockController.INSTANCE::restartBreakReminder;

    @Number(name = "Interval (minutes)", min = 1, max = 1440, category = "Recurring reminders", subcategory = "Reminder 1")
    public static int reminder1Minutes = 30;

    @Text(name = "Message", placeholder = "Drink water", category = "Recurring reminders", subcategory = "Reminder 1")
    public static String reminder1Message = "Take a short break";

    @HUD(name = "Reminder 1", category = "Recurring reminders", subcategory = "Reminder 1")
    public ReminderHud reminder1Hud = new ReminderHud(1);

    @Number(name = "Interval (minutes)", min = 1, max = 1440, category = "Recurring reminders", subcategory = "Reminder 2")
    public static int reminder2Minutes = 60;

    @Text(name = "Message", placeholder = "Drink water", category = "Recurring reminders", subcategory = "Reminder 2")
    public static String reminder2Message = "Check your posture";

    @HUD(name = "Reminder 2", category = "Recurring reminders", subcategory = "Reminder 2")
    public ReminderHud reminder2Hud = new ReminderHud(2);

    @Number(name = "Interval (minutes)", min = 1, max = 1440, category = "Recurring reminders", subcategory = "Reminder 3")
    public static int reminder3Minutes = 90;

    @Text(name = "Message", placeholder = "Drink water", category = "Recurring reminders", subcategory = "Reminder 3")
    public static String reminder3Message = "Look away from the screen";

    @HUD(name = "Reminder 3", category = "Recurring reminders", subcategory = "Reminder 3")
    public ReminderHud reminder3Hud = new ReminderHud(3);

    @Number(name = "Interval (minutes)", min = 1, max = 1440, category = "Recurring reminders", subcategory = "Reminder 4")
    public static int reminder4Minutes = 120;

    @Text(name = "Message", placeholder = "Drink water", category = "Recurring reminders", subcategory = "Reminder 4")
    public static String reminder4Message = "Stretch for a moment";

    @HUD(name = "Reminder 4", category = "Recurring reminders", subcategory = "Reminder 4")
    public ReminderHud reminder4Hud = new ReminderHud(4);

    @Number(name = "Interval (minutes)", min = 1, max = 1440, category = "Recurring reminders", subcategory = "Reminder 5")
    public static int reminder5Minutes = 180;

    @Text(name = "Message", placeholder = "Drink water", category = "Recurring reminders", subcategory = "Reminder 5")
    public static String reminder5Message = "Take a moment away from the game";

    @HUD(name = "Reminder 5", category = "Recurring reminders", subcategory = "Reminder 5")
    public ReminderHud reminder5Hud = new ReminderHud(5);

    public ClockConfig() {
        super(new Mod(ClockMod.NAME, ModType.HUD), ClockMod.MOD_ID + ".json");
        initialize();
        if (configRevision < 1) {
            reminder2Hud.setHudEnabled(false);
            reminder3Hud.setHudEnabled(false);
            reminder4Hud.setHudEnabled(false);
            reminder5Hud.setHudEnabled(false);
            configRevision = 1;
            save();
        }
    }

    public static boolean reminderEnabled(int index) {
        if (ClockMod.config == null) {
            return index == 1;
        }
        switch (index) {
        case 1:
            return ClockMod.config.reminder1Hud.isReminderActive();
        case 2:
            return ClockMod.config.reminder2Hud.isReminderActive();
        case 3:
            return ClockMod.config.reminder3Hud.isReminderActive();
        case 4:
            return ClockMod.config.reminder4Hud.isReminderActive();
        case 5:
            return ClockMod.config.reminder5Hud.isReminderActive();
        default:
            return false;
        }
    }

    public static boolean breakReminderEnabled() {
        return ClockMod.config == null || ClockMod.config.breakHud.isReminderActive();
    }

    public static void showStopwatchHud() {
        if (ClockMod.config != null) {
            ClockMod.config.stopwatchHud.setHudEnabled(true);
        }
    }

    public static void showCountdownHud() {
        if (ClockMod.config != null) {
            ClockMod.config.countdownHud.setHudEnabled(true);
        }
    }

    public static int reminderIntervalMinutes(int index) {
        switch (index) {
        case 1:
            return reminder1Minutes;
        case 2:
            return reminder2Minutes;
        case 3:
            return reminder3Minutes;
        case 4:
            return reminder4Minutes;
        case 5:
            return reminder5Minutes;
        default:
            return 1;
        }
    }

    public static String reminderMessage(int index) {
        String message;
        switch (index) {
        case 1:
            message = reminder1Message;
            break;
        case 2:
            message = reminder2Message;
            break;
        case 3:
            message = reminder3Message;
            break;
        case 4:
            message = reminder4Message;
            break;
        case 5:
            message = reminder5Message;
            break;
        default:
            return "";
        }
        if (message == null) {
            return "";
        }
        message = message.replace('\r', ' ').replace('\n', ' ').trim();
        return message.length() > 100 ? message.substring(0, 100) : message;
    }
}
