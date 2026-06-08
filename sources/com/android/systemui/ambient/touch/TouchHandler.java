package com.android.systemui.ambient.touch;

import android.graphics.Rect;
import android.graphics.Region;
import com.android.systemui.ambient.touch.TouchMonitor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface TouchHandler {
    default Boolean isEnabled() {
        return Boolean.TRUE;
    }

    void onSessionStart(TouchMonitor.TouchSessionImpl touchSessionImpl);

    default void onDestroy() {
    }

    default void getTouchInitiationRegion(Rect rect, Region region, Rect rect2) {
    }
}
