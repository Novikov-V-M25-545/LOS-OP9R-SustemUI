package com.android.systemui.inputdevice.tutorial.ui.viewmodel;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RequiredHardware {
    public static final /* synthetic */ RequiredHardware[] $VALUES;
    public static final RequiredHardware KEYBOARD;
    public static final RequiredHardware TOUCHPAD;

    static {
        RequiredHardware requiredHardware = new RequiredHardware("TOUCHPAD", 0);
        TOUCHPAD = requiredHardware;
        RequiredHardware requiredHardware2 = new RequiredHardware("KEYBOARD", 1);
        KEYBOARD = requiredHardware2;
        RequiredHardware[] requiredHardwareArr = {requiredHardware, requiredHardware2};
        $VALUES = requiredHardwareArr;
        EnumEntriesKt.enumEntries(requiredHardwareArr);
    }

    public static RequiredHardware valueOf(String str) {
        return (RequiredHardware) Enum.valueOf(RequiredHardware.class, str);
    }

    public static RequiredHardware[] values() {
        return (RequiredHardware[]) $VALUES.clone();
    }
}
