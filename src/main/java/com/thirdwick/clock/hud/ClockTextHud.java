package com.thirdwick.clock.hud;

import cc.polyfrost.oneconfig.hud.SingleTextHud;

public abstract class ClockTextHud extends SingleTextHud {
    protected ClockTextHud(String title, boolean enabled, int x, int y) {
        super(title, enabled, x, y);
    }

    @Override
    protected String getTextFrequent(boolean example) {
        return example ? getText(true) : null;
    }
}
