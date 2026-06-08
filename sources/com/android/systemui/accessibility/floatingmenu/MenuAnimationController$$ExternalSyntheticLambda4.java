package com.android.systemui.accessibility.floatingmenu;

import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringForce;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MenuAnimationController$$ExternalSyntheticLambda4 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ MenuAnimationController f$0;
    public /* synthetic */ Float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ DynamicAnimation.ViewProperty f$4;
    public /* synthetic */ SpringForce f$5;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        MenuAnimationController menuAnimationController = this.f$0;
        Float f3 = this.f$1;
        float f4 = this.f$2;
        float f5 = this.f$3;
        DynamicAnimation.ViewProperty viewProperty = this.f$4;
        SpringForce springForce = this.f$5;
        if (z) {
            return;
        }
        menuAnimationController.springMenuWith(viewProperty, springForce, f2, f3 != null ? f3.floatValue() : Math.max(f4, Math.min(f5, f)), true);
    }
}
