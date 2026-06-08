package com.android.systemui.screencapture;

import com.android.internal.logging.UiEventLogger;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ ScreenCaptureEvent[] $VALUES;
    public static final ScreenCaptureEvent SCREEN_CAPTURE_LARGE_SCREEN_CLOSE_UI_WITHOUT_CAPTURE;
    private int mId;

    static {
        ScreenCaptureEvent screenCaptureEvent = new ScreenCaptureEvent("SCREEN_CAPTURE_LARGE_SCREEN_CLOSE_UI_WITHOUT_CAPTURE", 0);
        screenCaptureEvent.mId = 2486;
        VarHandle.storeStoreFence();
        SCREEN_CAPTURE_LARGE_SCREEN_CLOSE_UI_WITHOUT_CAPTURE = screenCaptureEvent;
        ScreenCaptureEvent[] screenCaptureEventArr = {screenCaptureEvent};
        $VALUES = screenCaptureEventArr;
        EnumEntriesKt.enumEntries(screenCaptureEventArr);
    }

    public static ScreenCaptureEvent valueOf(String str) {
        return (ScreenCaptureEvent) Enum.valueOf(ScreenCaptureEvent.class, str);
    }

    public static ScreenCaptureEvent[] values() {
        return (ScreenCaptureEvent[]) $VALUES.clone();
    }

    public final int getId() {
        return this.mId;
    }
}
