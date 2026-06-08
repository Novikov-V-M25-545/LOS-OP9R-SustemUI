package com.android.systemui.animation.back;

import android.window.BackEvent;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlingOnBackAnimationCallback$backInvokedFlingUpdateListener$1 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ FlingOnBackAnimationCallback this$0;

    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        FlingOnBackAnimationCallback flingOnBackAnimationCallback = this.this$0;
        BackEvent backEvent = flingOnBackAnimationCallback.lastBackEvent;
        if (backEvent != null) {
            flingOnBackAnimationCallback.onBackProgressedCompat(new BackEvent(backEvent.getTouchX(), backEvent.getTouchY(), f / 100.0f, backEvent.getSwipeEdge(), backEvent.getFrameTimeMillis()));
        }
    }
}
