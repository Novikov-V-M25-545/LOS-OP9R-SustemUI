package com.android.wm.shell.pip2.phone;

import android.graphics.Rect;
import com.android.wm.shell.common.pip.PipPerfHintController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipResizeGestureHandler$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ PipResizeGestureHandler f$0;
    public /* synthetic */ Rect f$1;

    @Override // java.lang.Runnable
    public final void run() {
        PipResizeGestureHandler pipResizeGestureHandler = this.f$0;
        Rect rect = this.f$1;
        pipResizeGestureHandler.mUserResizeBounds.set(rect);
        pipResizeGestureHandler.mCtrlType = 0;
        pipResizeGestureHandler.mAngle = 0.0f;
        pipResizeGestureHandler.mOngoingPinchToResize = false;
        pipResizeGestureHandler.mAllowGesture = false;
        pipResizeGestureHandler.mThresholdCrossed = false;
        PipPerfHintController.PipHighPerfSession pipHighPerfSession = pipResizeGestureHandler.mPipHighPerfSession;
        if (pipHighPerfSession != null) {
            pipHighPerfSession.close();
            pipResizeGestureHandler.mPipHighPerfSession = null;
        }
        pipResizeGestureHandler.mPipScheduler.scheduleFinishPipBoundsChange(rect);
    }
}
