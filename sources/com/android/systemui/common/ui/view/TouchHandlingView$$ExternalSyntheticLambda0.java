package com.android.systemui.common.ui.view;

import android.content.Context;
import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.android.systemui.log.TouchHandlingViewLogger;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TouchHandlingView$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ TouchHandlingView f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ TouchHandlingViewLogger f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        TouchHandlingView touchHandlingView = this.f$1;
        Function0 function0 = this.f$2;
        int i = this.f$3;
        TouchHandlingViewLogger touchHandlingViewLogger = this.f$4;
        TouchHandlingView$$ExternalSyntheticLambda1 touchHandlingView$$ExternalSyntheticLambda1 = new TouchHandlingView$$ExternalSyntheticLambda1(0);
        touchHandlingView$$ExternalSyntheticLambda1.f$0 = touchHandlingView;
        VarHandle.storeStoreFence();
        TouchHandlingView$interactionHandler$2$2 touchHandlingView$interactionHandler$2$2 = new TouchHandlingView$interactionHandler$2$2(0, touchHandlingView, TouchHandlingView.class, "isAttachedToWindow", "isAttachedToWindow()Z", 0);
        TouchHandlingView$$ExternalSyntheticLambda1 touchHandlingView$$ExternalSyntheticLambda12 = new TouchHandlingView$$ExternalSyntheticLambda1(1);
        touchHandlingView$$ExternalSyntheticLambda12.f$0 = touchHandlingView;
        VarHandle.storeStoreFence();
        TouchHandlingView$$ExternalSyntheticLambda1 touchHandlingView$$ExternalSyntheticLambda13 = new TouchHandlingView$$ExternalSyntheticLambda1(2);
        touchHandlingView$$ExternalSyntheticLambda13.f$0 = touchHandlingView;
        VarHandle.storeStoreFence();
        TouchHandlingView$$ExternalSyntheticLambda4 touchHandlingView$$ExternalSyntheticLambda4 = new TouchHandlingView$$ExternalSyntheticLambda4();
        VarHandle.storeStoreFence();
        final TouchHandlingViewInteractionHandler touchHandlingViewInteractionHandler = new TouchHandlingViewInteractionHandler();
        touchHandlingViewInteractionHandler.postDelayed = touchHandlingView$$ExternalSyntheticLambda1;
        touchHandlingViewInteractionHandler.isAttachedToWindow = touchHandlingView$interactionHandler$2$2;
        touchHandlingViewInteractionHandler.onLongPressDetected = touchHandlingView$$ExternalSyntheticLambda12;
        touchHandlingViewInteractionHandler.onSingleTapDetected = touchHandlingView$$ExternalSyntheticLambda13;
        touchHandlingViewInteractionHandler.onDoubleTapDetected = touchHandlingView$$ExternalSyntheticLambda4;
        touchHandlingViewInteractionHandler.longPressDuration = function0;
        touchHandlingViewInteractionHandler.allowedTouchSlop = i;
        touchHandlingViewInteractionHandler.logger = touchHandlingViewLogger;
        touchHandlingViewInteractionHandler.lastEventDownCoordinate = new Point(-1, -1);
        touchHandlingViewInteractionHandler.gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.common.ui.view.TouchHandlingViewInteractionHandler$gestureDetector$1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                TouchHandlingViewInteractionHandler touchHandlingViewInteractionHandler2 = touchHandlingViewInteractionHandler;
                if (!touchHandlingViewInteractionHandler2.isDoubleTapHandlingEnabled) {
                    return false;
                }
                touchHandlingViewInteractionHandler2.doubleTapAwaitingUp = true;
                touchHandlingViewInteractionHandler2.lastDoubleTapDownEventTime = Long.valueOf(motionEvent.getEventTime());
                return true;
            }
        });
        touchHandlingViewInteractionHandler.doubleTapTimeoutMillis = ViewConfiguration.get(context).getDoubleTapTimeoutMillis();
        VarHandle.storeStoreFence();
        return touchHandlingViewInteractionHandler;
    }
}
