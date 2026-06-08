package com.android.wm.shell.pip.phone;

import android.graphics.Rect;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipResizeGestureHandler$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipResizeGestureHandler f$0;

    public /* synthetic */ PipResizeGestureHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        PipResizeGestureHandler pipResizeGestureHandler = this.f$0;
        switch (i) {
            case 0:
                pipResizeGestureHandler.mUserResizeBounds.set((Rect) obj);
                pipResizeGestureHandler.mMotionHelper.synchronizePinnedStackBounds();
                pipResizeGestureHandler.mUpdateMovementBoundsRunnable.run();
                pipResizeGestureHandler.mCtrlType = 0;
                pipResizeGestureHandler.mAngle = 0.0f;
                pipResizeGestureHandler.mOngoingPinchToResize = false;
                pipResizeGestureHandler.mAllowGesture = false;
                pipResizeGestureHandler.mThresholdCrossed = false;
                break;
            default:
                pipResizeGestureHandler.getClass();
                break;
        }
    }
}
