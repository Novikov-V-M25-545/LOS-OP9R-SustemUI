package com.android.systemui.flashlight.shared.logger;

import com.android.internal.logging.UiEventLogger;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlashlightUiEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ FlashlightUiEvent[] $VALUES;
    public static final FlashlightUiEvent FLASHLIGHT_SLIDER_SET_LEVEL;
    private int eventId;

    static {
        FlashlightUiEvent flashlightUiEvent = new FlashlightUiEvent("FLASHLIGHT_SLIDER_SET_LEVEL", 0);
        flashlightUiEvent.eventId = 2285;
        VarHandle.storeStoreFence();
        FLASHLIGHT_SLIDER_SET_LEVEL = flashlightUiEvent;
        FlashlightUiEvent[] flashlightUiEventArr = {flashlightUiEvent};
        $VALUES = flashlightUiEventArr;
        EnumEntriesKt.enumEntries(flashlightUiEventArr);
    }

    public static FlashlightUiEvent valueOf(String str) {
        return (FlashlightUiEvent) Enum.valueOf(FlashlightUiEvent.class, str);
    }

    public static FlashlightUiEvent[] values() {
        return (FlashlightUiEvent[]) $VALUES.clone();
    }

    public final int getId() {
        return this.eventId;
    }
}
