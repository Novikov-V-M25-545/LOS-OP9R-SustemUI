package com.android.systemui.statusbar.pipeline.shared.ui.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiToggleState {
    public static final /* synthetic */ WifiToggleState[] $VALUES;
    public static final WifiToggleState Normal;
    public static final WifiToggleState Pausing;
    public static final WifiToggleState Scanning;

    static {
        WifiToggleState wifiToggleState = new WifiToggleState("Normal", 0);
        Normal = wifiToggleState;
        WifiToggleState wifiToggleState2 = new WifiToggleState("Pausing", 1);
        Pausing = wifiToggleState2;
        WifiToggleState wifiToggleState3 = new WifiToggleState("Scanning", 2);
        Scanning = wifiToggleState3;
        WifiToggleState[] wifiToggleStateArr = {wifiToggleState, wifiToggleState2, wifiToggleState3};
        $VALUES = wifiToggleStateArr;
        EnumEntriesKt.enumEntries(wifiToggleStateArr);
    }

    public static WifiToggleState valueOf(String str) {
        return (WifiToggleState) Enum.valueOf(WifiToggleState.class, str);
    }

    public static WifiToggleState[] values() {
        return (WifiToggleState[]) $VALUES.clone();
    }
}
