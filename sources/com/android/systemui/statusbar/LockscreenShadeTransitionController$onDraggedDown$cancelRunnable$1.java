package com.android.systemui.statusbar;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.phone.LSShadeTransitionLogger$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1 implements Runnable {
    public /* synthetic */ LockscreenShadeTransitionController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        LogBuffer logBuffer = this.this$0.logger.buffer;
        logBuffer.commit(logBuffer.obtain("LockscreenShadeTransitionController", LogLevel.INFO, new LSShadeTransitionLogger$$ExternalSyntheticLambda0(12), null));
        this.this$0.setDragDownAmountAnimated(0.0f, 0L, null);
    }
}
