package com.android.systemui.keyguard.ui;

import android.view.MotionEvent;
import com.android.systemui.statusbar.gesture.SwipeUpGestureHandler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SwipeUpAnywhereGestureHandler extends SwipeUpGestureHandler {
    @Override // com.android.systemui.statusbar.gesture.SwipeUpGestureHandler
    public final boolean startOfGestureIsWithinBounds(MotionEvent motionEvent) {
        return true;
    }
}
