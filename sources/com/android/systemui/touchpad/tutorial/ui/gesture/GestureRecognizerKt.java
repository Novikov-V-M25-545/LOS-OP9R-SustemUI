package com.android.systemui.touchpad.tutorial.ui.gesture;

import android.view.MotionEvent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class GestureRecognizerKt {
    public static final boolean isMultifingerTouchpadSwipe(MotionEvent motionEvent) {
        return motionEvent.getClassification() == 4 || motionEvent.getClassification() == 3;
    }

    public static final boolean isNFingerTouchpadSwipe(MotionEvent motionEvent, int i) {
        return motionEvent.getClassification() == 4 && motionEvent.getAxisValue(53) == ((float) i);
    }
}
