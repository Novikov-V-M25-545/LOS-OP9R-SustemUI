package com.android.wm.shell.pip2.phone;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.MotionEvent;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipPerfHintController;
import com.android.wm.shell.common.pip.PipPinchResizingAlgorithm;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipPinchToResizeHandler {
    public int mFirstIndex;
    public PhonePipMenuController mPhonePipMenuController;
    public PipPinchResizingAlgorithm mPinchResizingAlgorithm;
    public PipBoundsState mPipBoundsState;
    public PipResizeGestureHandler mPipResizeGestureHandler;
    public PipScheduler mPipScheduler;
    public int mSecondIndex;

    public final void onPinchResize(MotionEvent motionEvent, PointF pointF, PointF pointF2, Rect rect, PointF pointF3, PointF pointF4, Rect rect2, float f, Point point, Point point2) {
        int i;
        PhonePipMenuController phonePipMenuController = this.mPhonePipMenuController;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        PipResizeGestureHandler pipResizeGestureHandler = this.mPipResizeGestureHandler;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            this.mFirstIndex = -1;
            this.mSecondIndex = -1;
            pipResizeGestureHandler.mAllowGesture = false;
            pipResizeGestureHandler.finishResize();
        }
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        Rect bounds = pipBoundsState.getBounds();
        if (actionMasked == 5 && this.mFirstIndex == -1 && this.mSecondIndex == -1 && bounds.contains((int) motionEvent.getRawX(0), (int) motionEvent.getRawY(0)) && bounds.contains((int) motionEvent.getRawX(1), (int) motionEvent.getRawY(1))) {
            pipResizeGestureHandler.mAllowGesture = true;
            this.mFirstIndex = 0;
            this.mSecondIndex = 1;
            pointF.set(motionEvent.getRawX(0), motionEvent.getRawY(this.mFirstIndex));
            pointF2.set(motionEvent.getRawX(this.mSecondIndex), motionEvent.getRawY(this.mSecondIndex));
            rect.set(bounds);
            pointF3.set(pointF);
            pointF4.set(pointF4);
            rect2.set(rect);
            PipPerfHintController pipPerfHintController = pipResizeGestureHandler.mPipPerfHintController;
            if (pipPerfHintController != null) {
                PipResizeGestureHandler$$ExternalSyntheticLambda0 pipResizeGestureHandler$$ExternalSyntheticLambda0 = new PipResizeGestureHandler$$ExternalSyntheticLambda0();
                pipResizeGestureHandler$$ExternalSyntheticLambda0.f$0 = pipResizeGestureHandler;
                VarHandle.storeStoreFence();
                pipResizeGestureHandler.mPipHighPerfSession = pipPerfHintController.startSession(pipResizeGestureHandler$$ExternalSyntheticLambda0, "onPinchResize");
            }
        }
        if (actionMasked != 2 || (i = this.mFirstIndex) == -1 || this.mSecondIndex == -1) {
            return;
        }
        float rawX = motionEvent.getRawX(i);
        float rawY = motionEvent.getRawY(this.mFirstIndex);
        float rawX2 = motionEvent.getRawX(this.mSecondIndex);
        float rawY2 = motionEvent.getRawY(this.mSecondIndex);
        pointF3.set(rawX, rawY);
        pointF4.set(rawX2, rawY2);
        if (!pipResizeGestureHandler.mThresholdCrossed && (((float) Math.hypot(pointF4.x - pointF2.x, pointF4.y - pointF2.y)) > f || ((float) Math.hypot(pointF3.x - pointF.x, pointF3.y - pointF.y)) > f)) {
            pipResizeGestureHandler.pilferPointers();
            pipResizeGestureHandler.mThresholdCrossed = true;
            pointF.set(pointF3);
            pointF2.set(pointF4);
            if (phonePipMenuController.isMenuVisible()) {
                phonePipMenuController.hideMenu();
            }
        }
        if (pipResizeGestureHandler.mThresholdCrossed) {
            float fCalculateBoundsAndAngle = this.mPinchResizingAlgorithm.calculateBoundsAndAngle(pointF, pointF2, pointF3, pointF4, point, point2, rect, rect2);
            pipResizeGestureHandler.mAngle = fCalculateBoundsAndAngle;
            PipScheduler pipScheduler = this.mPipScheduler;
            pipScheduler.scheduleUserResizePip(rect2, fCalculateBoundsAndAngle, pipScheduler.mPipDisplayLayoutState.mDisplayId);
            pipBoundsState.setHasUserResizedPip();
        }
    }
}
