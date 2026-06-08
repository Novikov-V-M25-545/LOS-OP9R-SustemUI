package com.android.systemui.accessibility.hearingaid;

import com.android.internal.logging.UiEventLogger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HearingDevicesUiEventLogger {
    public final UiEventLogger uiEventLogger;

    public HearingDevicesUiEventLogger(UiEventLogger uiEventLogger) {
        this.uiEventLogger = uiEventLogger;
    }

    public final void log(UiEventLogger.UiEventEnum uiEventEnum, int i, String str) {
        this.uiEventLogger.log(uiEventEnum, i, str);
    }
}
