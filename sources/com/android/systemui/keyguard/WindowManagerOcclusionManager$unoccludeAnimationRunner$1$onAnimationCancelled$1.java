package com.android.systemui.keyguard;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerOcclusionManager$unoccludeAnimationRunner$1$onAnimationCancelled$1 implements Runnable {
    public /* synthetic */ WindowManagerOcclusionManager$unoccludeAnimationRunner$1 this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator = this.this$0.unoccludeAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }
}
