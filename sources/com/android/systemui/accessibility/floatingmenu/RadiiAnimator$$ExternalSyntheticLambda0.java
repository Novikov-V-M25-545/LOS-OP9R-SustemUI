package com.android.systemui.accessibility.floatingmenu;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import com.android.systemui.accessibility.floatingmenu.MenuAnimationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RadiiAnimator$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ RadiiAnimator f$0;
    public /* synthetic */ MenuAnimationController.AnonymousClass1 f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        RadiiAnimator radiiAnimator = this.f$0;
        MenuAnimationController.AnonymousClass1 anonymousClass1 = this.f$1;
        ((GradientDrawable) ((InstantInsetLayerDrawable) anonymousClass1.this$0.mMenuView.getBackground()).getDrawable(0)).setCornerRadii(radiiAnimator.evaluate(valueAnimator.getAnimatedFraction()));
    }
}
