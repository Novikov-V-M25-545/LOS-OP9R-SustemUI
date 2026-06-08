package com.android.systemui.screencapture.common.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScreenCaptureType[] $VALUES;
    public static final ScreenCaptureType CAST;
    public static final ScreenCaptureType RECORD;
    public static final ScreenCaptureType SHARE_SCREEN;

    static {
        ScreenCaptureType screenCaptureType = new ScreenCaptureType("CAST", 0);
        CAST = screenCaptureType;
        ScreenCaptureType screenCaptureType2 = new ScreenCaptureType("RECORD", 1);
        RECORD = screenCaptureType2;
        ScreenCaptureType screenCaptureType3 = new ScreenCaptureType("SHARE_SCREEN", 2);
        SHARE_SCREEN = screenCaptureType3;
        ScreenCaptureType[] screenCaptureTypeArr = {screenCaptureType, screenCaptureType2, screenCaptureType3};
        $VALUES = screenCaptureTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(screenCaptureTypeArr);
    }

    public static ScreenCaptureType valueOf(String str) {
        return (ScreenCaptureType) Enum.valueOf(ScreenCaptureType.class, str);
    }

    public static ScreenCaptureType[] values() {
        return (ScreenCaptureType[]) $VALUES.clone();
    }
}
