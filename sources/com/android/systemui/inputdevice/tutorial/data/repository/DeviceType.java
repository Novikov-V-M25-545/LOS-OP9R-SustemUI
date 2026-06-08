package com.android.systemui.inputdevice.tutorial.data.repository;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceType {
    public static final /* synthetic */ DeviceType[] $VALUES;
    public static final DeviceType KEYBOARD;
    public static final DeviceType TOUCHPAD;

    static {
        DeviceType deviceType = new DeviceType("KEYBOARD", 0);
        KEYBOARD = deviceType;
        DeviceType deviceType2 = new DeviceType("TOUCHPAD", 1);
        TOUCHPAD = deviceType2;
        DeviceType[] deviceTypeArr = {deviceType, deviceType2};
        $VALUES = deviceTypeArr;
        EnumEntriesKt.enumEntries(deviceTypeArr);
    }

    public static DeviceType valueOf(String str) {
        return (DeviceType) Enum.valueOf(DeviceType.class, str);
    }

    public static DeviceType[] values() {
        return (DeviceType[]) $VALUES.clone();
    }
}
