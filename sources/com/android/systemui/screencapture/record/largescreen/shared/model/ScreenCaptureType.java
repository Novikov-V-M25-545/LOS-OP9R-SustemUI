package com.android.systemui.screencapture.record.largescreen.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureType {
    public static final /* synthetic */ ScreenCaptureType[] $VALUES;
    public static final ScreenCaptureType RECORDING;
    public static final ScreenCaptureType SCREENSHOT;

    static {
        ScreenCaptureType screenCaptureType = new ScreenCaptureType("SCREENSHOT", 0);
        SCREENSHOT = screenCaptureType;
        ScreenCaptureType screenCaptureType2 = new ScreenCaptureType("RECORDING", 1);
        RECORDING = screenCaptureType2;
        ScreenCaptureType[] screenCaptureTypeArr = {screenCaptureType, screenCaptureType2};
        $VALUES = screenCaptureTypeArr;
        EnumEntriesKt.enumEntries(screenCaptureTypeArr);
    }

    public static ScreenCaptureType valueOf(String str) {
        return (ScreenCaptureType) Enum.valueOf(ScreenCaptureType.class, str);
    }

    public static ScreenCaptureType[] values() {
        return (ScreenCaptureType[]) $VALUES.clone();
    }
}
