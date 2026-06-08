package com.android.systemui.power.shared.model;

import com.android.app.viewcapture.data.ViewNode;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WakeSleepReason {
    public static final /* synthetic */ WakeSleepReason[] $VALUES;
    public static final WakeSleepReason BIOMETRIC;
    public static final Companion Companion;
    public static final WakeSleepReason FOLD;
    public static final WakeSleepReason GESTURE;
    public static final WakeSleepReason KEY;
    public static final WakeSleepReason LID;
    public static final WakeSleepReason LIFT;
    public static final WakeSleepReason MOTION;
    public static final WakeSleepReason OTHER;
    public static final WakeSleepReason POWER_BUTTON;
    public static final WakeSleepReason SLEEP_BUTTON;
    public static final WakeSleepReason TAP;
    public static final WakeSleepReason TIMEOUT;
    public static final WakeSleepReason UNFOLD;
    private final boolean isTouch;
    private final int powerManagerWakeReason;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static WakeSleepReason fromPowerManagerWakeReason(int i) {
            if (i == 1) {
                return WakeSleepReason.POWER_BUTTON;
            }
            if (i == 4) {
                return WakeSleepReason.GESTURE;
            }
            if (i == 9) {
                return WakeSleepReason.LID;
            }
            if (i == 12) {
                return WakeSleepReason.UNFOLD;
            }
            if (i == 6) {
                return WakeSleepReason.KEY;
            }
            if (i == 7) {
                return WakeSleepReason.MOTION;
            }
            switch (i) {
                case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                    return WakeSleepReason.TAP;
                case 16:
                    return WakeSleepReason.LIFT;
                case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                    return WakeSleepReason.BIOMETRIC;
                default:
                    return WakeSleepReason.OTHER;
            }
        }
    }

    static {
        WakeSleepReason wakeSleepReason = new WakeSleepReason(0, 1, "POWER_BUTTON", false);
        POWER_BUTTON = wakeSleepReason;
        WakeSleepReason wakeSleepReason2 = new WakeSleepReason(1, 6, "SLEEP_BUTTON", false);
        SLEEP_BUTTON = wakeSleepReason2;
        WakeSleepReason wakeSleepReason3 = new WakeSleepReason(2, 15, "TAP", true);
        TAP = wakeSleepReason3;
        WakeSleepReason wakeSleepReason4 = new WakeSleepReason(3, 4, "GESTURE", true);
        GESTURE = wakeSleepReason4;
        WakeSleepReason wakeSleepReason5 = new WakeSleepReason(4, 6, "KEY", false);
        KEY = wakeSleepReason5;
        WakeSleepReason wakeSleepReason6 = new WakeSleepReason(5, 7, "MOTION", false);
        MOTION = wakeSleepReason6;
        WakeSleepReason wakeSleepReason7 = new WakeSleepReason(6, 9, "LID", false);
        LID = wakeSleepReason7;
        WakeSleepReason wakeSleepReason8 = new WakeSleepReason(7, 12, "UNFOLD", false);
        UNFOLD = wakeSleepReason8;
        WakeSleepReason wakeSleepReason9 = new WakeSleepReason(8, 16, "LIFT", false);
        LIFT = wakeSleepReason9;
        WakeSleepReason wakeSleepReason10 = new WakeSleepReason(9, 17, "BIOMETRIC", false);
        BIOMETRIC = wakeSleepReason10;
        WakeSleepReason wakeSleepReason11 = new WakeSleepReason(10, 0, "OTHER", false);
        OTHER = wakeSleepReason11;
        WakeSleepReason wakeSleepReason12 = new WakeSleepReason(11, 13, "FOLD", false);
        FOLD = wakeSleepReason12;
        WakeSleepReason wakeSleepReason13 = new WakeSleepReason(12, 2, "TIMEOUT", false);
        TIMEOUT = wakeSleepReason13;
        WakeSleepReason[] wakeSleepReasonArr = {wakeSleepReason, wakeSleepReason2, wakeSleepReason3, wakeSleepReason4, wakeSleepReason5, wakeSleepReason6, wakeSleepReason7, wakeSleepReason8, wakeSleepReason9, wakeSleepReason10, wakeSleepReason11, wakeSleepReason12, wakeSleepReason13};
        $VALUES = wakeSleepReasonArr;
        EnumEntriesKt.enumEntries(wakeSleepReasonArr);
        Companion = new Companion();
    }

    public WakeSleepReason(int i, int i2, String str, boolean z) {
        this.isTouch = z;
        this.powerManagerWakeReason = i2;
    }

    public static WakeSleepReason valueOf(String str) {
        return (WakeSleepReason) Enum.valueOf(WakeSleepReason.class, str);
    }

    public static WakeSleepReason[] values() {
        return (WakeSleepReason[]) $VALUES.clone();
    }

    public final int getPowerManagerWakeReason() {
        return this.powerManagerWakeReason;
    }
}
