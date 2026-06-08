package com.android.systemui.common.ui.view;

import com.android.systemui.log.TouchHandlingViewLogger;
import com.android.systemui.log.core.LogLevel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TouchHandlingViewInteractionHandler$scheduleLongPress$1 implements Runnable {
    public /* synthetic */ int $x;
    public /* synthetic */ int $y;
    public /* synthetic */ TouchHandlingViewInteractionHandler this$0;

    @Override // java.lang.Runnable
    public final void run() {
        TouchHandlingViewLogger touchHandlingViewLogger = this.this$0.logger;
        if (touchHandlingViewLogger != null) {
            touchHandlingViewLogger.logBuffer.log(touchHandlingViewLogger.tag, LogLevel.DEBUG, "long press event detected and dispatched", null);
        }
        TouchHandlingViewInteractionHandler touchHandlingViewInteractionHandler = this.this$0;
        int i = this.$x;
        int i2 = this.$y;
        if (((Boolean) ((TouchHandlingView$interactionHandler$2$2) touchHandlingViewInteractionHandler.isAttachedToWindow).invoke()).booleanValue()) {
            touchHandlingViewInteractionHandler.onLongPressDetected.invoke(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }
}
