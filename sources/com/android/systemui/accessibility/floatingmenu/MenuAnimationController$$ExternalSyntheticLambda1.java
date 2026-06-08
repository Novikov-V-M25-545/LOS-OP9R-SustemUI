package com.android.systemui.accessibility.floatingmenu;

import android.graphics.PointF;
import androidx.dynamicanimation.animation.DynamicAnimation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MenuAnimationController$$ExternalSyntheticLambda1 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ MenuAnimationController f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ boolean f$2;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        MenuAnimationController menuAnimationController = this.f$0;
        float f3 = this.f$1;
        boolean z2 = this.f$2;
        MenuView menuView = menuAnimationController.mMenuView;
        if (z || f != f3 || menuAnimationController.mPositionAnimations.values().stream().anyMatch(new MenuAnimationController$$ExternalSyntheticLambda5())) {
            return;
        }
        PointF pointF = new PointF(menuView.getTranslationX(), menuView.getTranslationY());
        menuView.mBoundsInParent.offsetTo((int) pointF.x, (int) pointF.y);
        menuAnimationController.constrainPositionAndUpdate(pointF, z2);
        MenuViewLayer$$ExternalSyntheticLambda0 menuViewLayer$$ExternalSyntheticLambda0 = menuAnimationController.mSpringAnimationsEndAction;
        if (menuViewLayer$$ExternalSyntheticLambda0 != null) {
            menuViewLayer$$ExternalSyntheticLambda0.run();
        }
    }
}
