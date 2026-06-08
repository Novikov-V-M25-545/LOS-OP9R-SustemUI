package com.android.systemui.ambient.touch;

import android.animation.ValueAnimator;
import com.android.systemui.ambient.touch.scrim.ScrimController;
import com.android.systemui.shade.ShadeExpansionChangeEvent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerSwipeTouchHandler$createExpansionAnimator$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ BouncerSwipeTouchHandler this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        BouncerSwipeTouchHandler bouncerSwipeTouchHandler = this.this$0;
        bouncerSwipeTouchHandler.currentExpansion = fFloatValue;
        ShadeExpansionChangeEvent shadeExpansionChangeEvent = new ShadeExpansionChangeEvent(fFloatValue, bouncerSwipeTouchHandler.expanded, true);
        ScrimController scrimController = bouncerSwipeTouchHandler.currentScrimController;
        if (scrimController != null) {
            scrimController.expand(shadeExpansionChangeEvent);
        }
    }
}
