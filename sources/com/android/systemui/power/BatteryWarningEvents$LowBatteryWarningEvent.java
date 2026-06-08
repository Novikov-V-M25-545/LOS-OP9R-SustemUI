package com.android.systemui.power;

import com.android.internal.logging.UiEventLogger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public enum BatteryWarningEvents$LowBatteryWarningEvent implements UiEventLogger.UiEventEnum {
    LOW_BATTERY_NOTIFICATION(1048),
    LOW_BATTERY_NOTIFICATION_TURN_ON(1049),
    LOW_BATTERY_NOTIFICATION_CANCEL(1050),
    LOW_BATTERY_NOTIFICATION_SETTINGS(1051),
    SAVER_CONFIRM_DIALOG(1052),
    SAVER_CONFIRM_OK(1053),
    SAVER_CONFIRM_CANCEL(1054),
    SAVER_CONFIRM_DISMISS(1055);

    private final int mId;

    BatteryWarningEvents$LowBatteryWarningEvent(int i) {
        this.mId = i;
    }

    public final int getId() {
        return this.mId;
    }
}
