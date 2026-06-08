package com.android.systemui.scrim;

import android.animation.ValueAnimator;
import com.android.internal.graphics.ColorUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrimDrawable$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ScrimDrawable f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ScrimDrawable scrimDrawable = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        scrimDrawable.getClass();
        scrimDrawable.mMainColor = ColorUtils.blendARGB(i, i2, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        scrimDrawable.invalidateSelf();
    }
}
