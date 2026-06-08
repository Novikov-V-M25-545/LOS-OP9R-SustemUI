package com.android.systemui.animation.back;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlingOnBackAnimationCallback$backInvokedFlingEndListener$1 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ FlingOnBackAnimationCallback this$0;

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        this.this$0.onBackInvokedCompat();
        this.this$0.reset();
    }
}
