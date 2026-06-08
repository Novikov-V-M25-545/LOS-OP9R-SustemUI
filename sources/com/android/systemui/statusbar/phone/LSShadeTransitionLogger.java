package com.android.systemui.statusbar.phone;

import android.util.DisplayMetrics;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LSShadeTransitionLogger {
    public LogBuffer buffer;
    public DisplayMetrics displayMetrics;
    public LockscreenGestureLogger lockscreenGestureLogger;

    public final void logAnimationCancelled(boolean z) {
        LogBuffer logBuffer = this.buffer;
        if (z) {
            logBuffer.commit(logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.DEBUG, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(15), null));
        } else {
            logBuffer.commit(logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.DEBUG, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(16), null));
        }
    }
}
