package com.thirdwick.clock.timer;

import com.thirdwick.clock.config.ClockConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class ClockController {
    public static final ClockController INSTANCE = new ClockController();

    private static final long NANOS_PER_MINUTE = 60_000_000_000L;
    private static final long NANOS_PER_HOUR = 60L * NANOS_PER_MINUTE;

    private boolean stopwatchRunning;
    private boolean stopwatchStarted;
    private long stopwatchElapsedNanos;
    private long stopwatchStartedAtNanos;

    private boolean countdownRunning;
    private boolean countdownStarted;
    private boolean countdownComplete;
    private long countdownRemainingNanos;
    private long countdownEndsAtNanos;

    private boolean inSession;
    private boolean breakReminderWasEnabled;
    private long sessionElapsedNanos;
    private long lastSessionTickNanos;
    private long lastBreakReminderAtNanos;
    private final long[] lastReminderAtNanos = new long[5];
    private final boolean[] reminderWasEnabled = new boolean[5];

    private ClockController() {
    }

    public void toggleStopwatch() {
        long now = System.nanoTime();
        if (stopwatchRunning) {
            stopwatchElapsedNanos += now - stopwatchStartedAtNanos;
            stopwatchRunning = false;
        } else {
            stopwatchStartedAtNanos = now;
            stopwatchRunning = true;
            stopwatchStarted = true;
            ClockConfig.showStopwatchHud();
        }
    }

    public void resetStopwatch() {
        stopwatchElapsedNanos = 0L;
        stopwatchRunning = false;
        stopwatchStarted = false;
    }

    public void toggleCountdown() {
        long now = System.nanoTime();
        if (countdownRunning) {
            countdownRemainingNanos = Math.max(0L, countdownEndsAtNanos - now);
            countdownRunning = false;
            return;
        }
        if (!countdownStarted || countdownComplete) {
            long configuredSeconds = Math.max(0L, ClockConfig.countdownMinutes) * 60L
                    + Math.max(0L, Math.min(59, ClockConfig.countdownSeconds));
            countdownRemainingNanos = configuredSeconds * 1_000_000_000L;
            countdownComplete = false;
            countdownStarted = true;
        }
        if (countdownRemainingNanos <= 0L) {
            countdownComplete = true;
            countdownStarted = false;
            notifyPlayer("Countdown duration must be greater than zero.");
            return;
        }
        countdownEndsAtNanos = now + countdownRemainingNanos;
        countdownRunning = true;
        ClockConfig.showCountdownHud();
    }

    public void resetCountdown() {
        countdownRunning = false;
        countdownStarted = false;
        countdownComplete = false;
        countdownRemainingNanos = 0L;
    }

    public void restartBreakReminder() {
        if (inSession) {
            lastBreakReminderAtNanos = sessionElapsedNanos;
            breakReminderWasEnabled = true;
        }
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        long now = System.nanoTime();
        updateStopwatch(now);
        updateCountdown(now);
        updateSession(now);
    }

    private void updateStopwatch(long now) {
        if (stopwatchRunning) {
            stopwatchElapsedNanos += Math.max(0L, now - stopwatchStartedAtNanos);
            stopwatchStartedAtNanos = now;
        }
    }

    private void updateCountdown(long now) {
        if (countdownRunning && now >= countdownEndsAtNanos) {
            countdownRemainingNanos = 0L;
            countdownRunning = false;
            countdownStarted = false;
            countdownComplete = true;
            notifyPlayer("Countdown finished.");
        }
    }

    private void updateSession(long now) {
        Minecraft minecraft = Minecraft.getMinecraft();
        boolean hasWorld = minecraft.thePlayer != null && minecraft.theWorld != null;
        if (!hasWorld) {
            inSession = false;
            breakReminderWasEnabled = false;
            sessionElapsedNanos = 0L;
            lastSessionTickNanos = now;
            lastBreakReminderAtNanos = 0L;
            for (int i = 0; i < lastReminderAtNanos.length; i++) {
                lastReminderAtNanos[i] = 0L;
                reminderWasEnabled[i] = false;
            }
            return;
        }

        if (!inSession) {
            inSession = true;
            sessionElapsedNanos = 0L;
            breakReminderWasEnabled = false;
            lastBreakReminderAtNanos = 0L;
            lastSessionTickNanos = now;
        } else {
            sessionElapsedNanos += Math.max(0L, now - lastSessionTickNanos);
            lastSessionTickNanos = now;
        }

        updateBreakReminder();

        for (int i = 1; i <= 5; i++) {
            boolean enabled = ClockConfig.reminderEnabled(i);
            int index = i - 1;
            if (!enabled) {
                reminderWasEnabled[index] = false;
                continue;
            }
            if (!reminderWasEnabled[index]) {
                lastReminderAtNanos[index] = sessionElapsedNanos;
                reminderWasEnabled[index] = true;
            }
            long interval = Math.max(1, ClockConfig.reminderIntervalMinutes(i)) * NANOS_PER_MINUTE;
            if (sessionElapsedNanos - lastReminderAtNanos[index] >= interval) {
                String message = ClockConfig.reminderMessage(i);
                notifyPlayer(message == null || message.trim().isEmpty() ? "Recurring reminder." : message.trim());
                lastReminderAtNanos[index] = sessionElapsedNanos;
            }
        }
    }

    private void updateBreakReminder() {
        if (!ClockConfig.breakReminderEnabled()) {
            breakReminderWasEnabled = false;
            return;
        }
        if (!breakReminderWasEnabled) {
            lastBreakReminderAtNanos = sessionElapsedNanos;
            breakReminderWasEnabled = true;
        }
        long interval = Math.max(1, ClockConfig.breakReminderHours) * NANOS_PER_HOUR;
        if (sessionElapsedNanos - lastBreakReminderAtNanos >= interval) {
            notifyPlayer(
                    "You have been playing for " + ClockConfig.breakReminderHours + " hours. Consider taking a break.");
            lastBreakReminderAtNanos = sessionElapsedNanos;
        }
    }

    private void notifyPlayer(String message) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (minecraft.thePlayer == null) {
            return;
        }
        minecraft.thePlayer.addChatMessage(new ChatComponentText("\u00a76[Clock] \u00a7e" + message));
        if (ClockConfig.playAlertSounds) {
            minecraft.getSoundHandler()
                    .playSound(PositionedSoundRecord.create(new ResourceLocation("random.orb"), 1.0F));
        }
    }

    public boolean isStopwatchRunning() {
        return stopwatchRunning;
    }

    public boolean hasStopwatchStarted() {
        return stopwatchStarted;
    }

    public long getStopwatchElapsedNanos() {
        return stopwatchElapsedNanos
                + (stopwatchRunning ? Math.max(0L, System.nanoTime() - stopwatchStartedAtNanos) : 0L);
    }

    public boolean isCountdownRunning() {
        return countdownRunning;
    }

    public boolean hasCountdownStarted() {
        return countdownStarted;
    }

    public boolean isCountdownComplete() {
        return countdownComplete;
    }

    public long getCountdownRemainingNanos() {
        return countdownRunning ? Math.max(0L, countdownEndsAtNanos - System.nanoTime()) : countdownRemainingNanos;
    }

    public boolean isInSession() {
        return inSession;
    }

    public long getSessionElapsedNanos() {
        return sessionElapsedNanos;
    }

    public long getNanosUntilNextBreak() {
        long interval = Math.max(1, ClockConfig.breakReminderHours) * NANOS_PER_HOUR;
        if (!inSession || !breakReminderWasEnabled) {
            return interval;
        }
        return Math.max(0L, interval - (sessionElapsedNanos - lastBreakReminderAtNanos));
    }

    public long getNanosUntilReminder(int reminderIndex) {
        if (reminderIndex < 1 || reminderIndex > 5) {
            return 0L;
        }
        int index = reminderIndex - 1;
        long interval = Math.max(1, ClockConfig.reminderIntervalMinutes(reminderIndex)) * NANOS_PER_MINUTE;
        if (!reminderWasEnabled[index]) {
            return interval;
        }
        return Math.max(0L, interval - (sessionElapsedNanos - lastReminderAtNanos[index]));
    }
}
