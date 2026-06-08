package com.android.systemui.touchpad.tutorial.ui.gesture;

import android.util.MathUtils;
import android.view.MotionEvent;
import com.android.systemui.touchpad.tutorial.ui.gesture.GestureState;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.GestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecentAppsGestureRecognizer implements GestureRecognizer {
    public DistanceTracker distanceTracker;
    public int gestureDistanceThresholdPx;
    public Function1 gestureStateChangedCallback;
    public float velocityThresholdPxPerMs;
    public VerticalVelocityTracker velocityTracker;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        if (GestureRecognizerKt.isMultifingerTouchpadSwipe(motionEvent)) {
            boolean zIsNFingerTouchpadSwipe = GestureRecognizerKt.isNFingerTouchpadSwipe(motionEvent, 3);
            GestureState.Error error = GestureState.Error.INSTANCE;
            if (!zIsNFingerTouchpadSwipe) {
                if (motionEvent.getActionMasked() == 1) {
                    this.gestureStateChangedCallback.invoke(error);
                    return;
                }
                return;
            }
            DistanceGestureState distanceGestureStateProcessEvent = this.distanceTracker.processEvent(motionEvent);
            this.velocityTracker.accept(motionEvent);
            Function1 function1 = this.gestureStateChangedCallback;
            if (distanceGestureStateProcessEvent instanceof Finished) {
                if ((-((Finished) distanceGestureStateProcessEvent).deltaY) < this.gestureDistanceThresholdPx || Math.abs(this.velocityTracker.velocityTracker.calculateVelocity() / 1000) > this.velocityThresholdPxPerMs) {
                    function1.invoke(error);
                    return;
                } else {
                    function1.invoke(GestureState.Finished.INSTANCE);
                    return;
                }
            }
            if (distanceGestureStateProcessEvent instanceof Moving) {
                function1.invoke(new GestureState.InProgress(MathUtils.saturate((-((Moving) distanceGestureStateProcessEvent).deltaY) / this.gestureDistanceThresholdPx), 2));
            } else if (distanceGestureStateProcessEvent instanceof Started) {
                function1.invoke(new GestureState.InProgress(0.0f, 3));
            }
        }
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer
    public final void addGestureStateCallback(GestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda0 gestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda0) {
        this.gestureStateChangedCallback = gestureRecognizerAdapter$gestureStateAsFlow$1$$ExternalSyntheticLambda0;
    }

    @Override // com.android.systemui.touchpad.tutorial.ui.gesture.GestureRecognizer
    public final void clearGestureStateCallback() {
        this.gestureStateChangedCallback = new BackGestureRecognizer$$ExternalSyntheticLambda0();
    }
}
