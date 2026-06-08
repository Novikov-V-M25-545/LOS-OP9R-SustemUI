package com.android.systemui.statusbar.phone;

import com.android.systemui.plugins.qs.QS;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarLocation {
    public static final /* synthetic */ StatusBarLocation[] $VALUES;
    public static final StatusBarLocation HOME;
    public static final StatusBarLocation KEYGUARD;
    public static final StatusBarLocation QS;
    public static final StatusBarLocation SHADE_CARRIER_GROUP;

    static {
        StatusBarLocation statusBarLocation = new StatusBarLocation("HOME", 0);
        HOME = statusBarLocation;
        StatusBarLocation statusBarLocation2 = new StatusBarLocation("KEYGUARD", 1);
        KEYGUARD = statusBarLocation2;
        StatusBarLocation statusBarLocation3 = new StatusBarLocation(QS.TAG, 2);
        QS = statusBarLocation3;
        StatusBarLocation statusBarLocation4 = new StatusBarLocation("SHADE_CARRIER_GROUP", 3);
        SHADE_CARRIER_GROUP = statusBarLocation4;
        StatusBarLocation[] statusBarLocationArr = {statusBarLocation, statusBarLocation2, statusBarLocation3, statusBarLocation4};
        $VALUES = statusBarLocationArr;
        EnumEntriesKt.enumEntries(statusBarLocationArr);
    }

    public static StatusBarLocation valueOf(String str) {
        return (StatusBarLocation) Enum.valueOf(StatusBarLocation.class, str);
    }

    public static StatusBarLocation[] values() {
        return (StatusBarLocation[]) $VALUES.clone();
    }
}
