package com.android.systemui.screencapture.record.largescreen.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureRegion {
    public static final /* synthetic */ ScreenCaptureRegion[] $VALUES;
    public static final ScreenCaptureRegion FULLSCREEN;
    public static final ScreenCaptureRegion PARTIAL;

    static {
        ScreenCaptureRegion screenCaptureRegion = new ScreenCaptureRegion("FULLSCREEN", 0);
        FULLSCREEN = screenCaptureRegion;
        ScreenCaptureRegion screenCaptureRegion2 = new ScreenCaptureRegion("PARTIAL", 1);
        PARTIAL = screenCaptureRegion2;
        ScreenCaptureRegion[] screenCaptureRegionArr = {screenCaptureRegion, screenCaptureRegion2, new ScreenCaptureRegion("APP_WINDOW", 2)};
        $VALUES = screenCaptureRegionArr;
        EnumEntriesKt.enumEntries(screenCaptureRegionArr);
    }

    public static ScreenCaptureRegion valueOf(String str) {
        return (ScreenCaptureRegion) Enum.valueOf(ScreenCaptureRegion.class, str);
    }

    public static ScreenCaptureRegion[] values() {
        return (ScreenCaptureRegion[]) $VALUES.clone();
    }
}
