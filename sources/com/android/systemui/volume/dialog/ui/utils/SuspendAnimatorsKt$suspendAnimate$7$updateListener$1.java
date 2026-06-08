package com.android.systemui.volume.dialog.ui.utils;

import androidx.dynamicanimation.animation.DynamicAnimation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SuspendAnimatorsKt$suspendAnimate$7$updateListener$1 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ Function1 $onAnimationUpdate;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        this.$onAnimationUpdate.invoke(Float.valueOf(f));
    }
}
