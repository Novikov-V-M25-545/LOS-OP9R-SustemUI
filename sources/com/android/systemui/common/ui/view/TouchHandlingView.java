package com.android.systemui.common.ui.view;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.android.systemui.common.ui.view.TouchHandlingView;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.TouchHandlingViewLogger;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shade.DispatchTouchLogger;
import com.android.systemui.shade.DispatchTouchLogger$$ExternalSyntheticLambda0;
import com.android.systemui.shade.TouchLogger;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class TouchHandlingView extends View {
    public static final /* synthetic */ int $r8$clinit = 0;
    public AccessibilityNodeInfo.AccessibilityAction accessibilityHintLongPressAction;
    public final Lazy interactionHandler$delegate;
    public Listener listener;

    public TouchHandlingView(Context context, AttributeSet attributeSet, Function0 function0, int i, TouchHandlingViewLogger touchHandlingViewLogger) {
        super(context, attributeSet);
        setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.systemui.common.ui.view.TouchHandlingView$setupAccessibilityDelegate$1
            @Override // android.view.View.AccessibilityDelegate
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                if (!this.this$0.getInteractionHandler().isLongPressHandlingEnabled || (accessibilityAction = this.this$0.accessibilityHintLongPressAction) == null) {
                    return;
                }
                accessibilityNodeInfo.addAction(accessibilityAction);
            }

            @Override // android.view.View.AccessibilityDelegate
            public final boolean performAccessibilityAction(View view, int i2, Bundle bundle) {
                if (!this.this$0.getInteractionHandler().isLongPressHandlingEnabled || i2 != 32) {
                    return super.performAccessibilityAction(view, i2, bundle);
                }
                TouchHandlingView touchHandlingView = view instanceof TouchHandlingView ? (TouchHandlingView) view : null;
                if (touchHandlingView == null) {
                    return false;
                }
                TouchHandlingView.Listener listener = this.this$0.listener;
                if (listener != null) {
                    listener.onLongPressDetected(touchHandlingView, true);
                }
                return true;
            }
        });
        TouchHandlingView$$ExternalSyntheticLambda0 touchHandlingView$$ExternalSyntheticLambda0 = new TouchHandlingView$$ExternalSyntheticLambda0();
        touchHandlingView$$ExternalSyntheticLambda0.f$0 = context;
        touchHandlingView$$ExternalSyntheticLambda0.f$1 = this;
        touchHandlingView$$ExternalSyntheticLambda0.f$2 = function0;
        touchHandlingView$$ExternalSyntheticLambda0.f$3 = i;
        touchHandlingView$$ExternalSyntheticLambda0.f$4 = touchHandlingViewLogger;
        VarHandle.storeStoreFence();
        this.interactionHandler$delegate = LazyKt__LazyJVMKt.lazy(touchHandlingView$$ExternalSyntheticLambda0);
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        DispatchTouchLogger dispatchTouchLogger = TouchLogger.touchLogger;
        if (dispatchTouchLogger != null) {
            LogBuffer logBuffer = dispatchTouchLogger.buffer;
            LogLevel logLevel = LogLevel.DEBUG;
            DispatchTouchLogger$$ExternalSyntheticLambda0 dispatchTouchLogger$$ExternalSyntheticLambda0 = new DispatchTouchLogger$$ExternalSyntheticLambda0();
            dispatchTouchLogger$$ExternalSyntheticLambda0.f$0 = dispatchTouchLogger;
            VarHandle.storeStoreFence();
            LogMessage logMessageObtain = logBuffer.obtain("systemui.shade.touch", logLevel, dispatchTouchLogger$$ExternalSyntheticLambda0, null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = "long_press";
            logMessageImpl.int1 = motionEvent.getAction();
            logMessageImpl.long1 = motionEvent.getDownTime();
            logMessageImpl.bool1 = zDispatchTouchEvent;
            logBuffer.commit(logMessageObtain);
        }
        return zDispatchTouchEvent;
    }

    public final TouchHandlingViewInteractionHandler getInteractionHandler() {
        return (TouchHandlingViewInteractionHandler) this.interactionHandler$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.common.ui.view.TouchHandlingView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Listener {
        void onLongPressDetected(View view, boolean z);

        default void onSingleTapDetected(int i, int i2) {
        }
    }
}
