package com.android.systemui.keyguard.ui.binder;

import androidx.dynamicanimation.animation.DynamicAnimation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSurfaceBehindParamsApplier$translateYSpring$1$2 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ KeyguardSurfaceBehindParamsApplier this$0;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        try {
            KeyguardSurfaceBehindParamsApplier keyguardSurfaceBehindParamsApplier = this.this$0;
            keyguardSurfaceBehindParamsApplier.animatingFromTranslationY = Float.NaN;
            keyguardSurfaceBehindParamsApplier.updateIsAnimatingSurface();
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
    }
}
