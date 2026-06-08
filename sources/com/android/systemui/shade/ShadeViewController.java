package com.android.systemui.shade;

import android.view.MotionEvent;
import com.android.systemui.statusbar.policy.BrightnessMirrorController$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ShadeViewController {
    void cancelInputFocusTransfer();

    void finishInputFocusTransfer(float f);

    ShadeFoldAnimator getShadeFoldAnimator$1();

    ShadeHeadsUpTracker getShadeHeadsUpTracker$1();

    boolean handleExternalInterceptTouch(MotionEvent motionEvent);

    boolean handleExternalTouch(MotionEvent motionEvent);

    boolean isViewEnabled();

    void onStatusBarLongPress(MotionEvent motionEvent);

    void setAlpha(int i, boolean z);

    void setAlphaChangeAnimationEndAction(BrightnessMirrorController$$ExternalSyntheticLambda0 brightnessMirrorController$$ExternalSyntheticLambda0);

    void setQsScrimEnabled(boolean z);

    void startExpandLatencyTracking();

    void startInputFocusTransfer();

    void updateSystemUiStateFlags();

    void updateTouchableRegion();
}
