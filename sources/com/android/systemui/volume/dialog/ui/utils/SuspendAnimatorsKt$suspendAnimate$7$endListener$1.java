package com.android.systemui.volume.dialog.ui.utils;

import androidx.dynamicanimation.animation.DynamicAnimation;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SuspendAnimatorsKt$suspendAnimate$7$endListener$1 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ CancellableContinuationImpl $continuation;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
        if (cancellableContinuationImpl.isCancelled$1() || cancellableContinuationImpl.isCompleted()) {
            return;
        }
        cancellableContinuationImpl.resumeWith(Unit.INSTANCE);
    }
}
