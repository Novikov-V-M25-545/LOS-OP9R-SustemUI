package com.android.systemui.classifier;

import android.view.KeyEvent;
import android.view.MotionEvent;
import com.android.systemui.classifier.FalsingClassifier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface FalsingCollector {
    void avoidGesture();

    void init();

    void onA11yAction();

    void onBouncerHidden();

    void onBouncerShown();

    void onKeyEvent(KeyEvent keyEvent);

    void onMotionEventComplete();

    void onScreenOff();

    void onScreenOnFromTouch();

    void onScreenTurningOn();

    void onSuccessfulUnlock();

    void onTouchEvent(MotionEvent motionEvent);

    void setShowingAod(boolean z);

    void updateFalseConfidence(FalsingClassifier.Result result);
}
