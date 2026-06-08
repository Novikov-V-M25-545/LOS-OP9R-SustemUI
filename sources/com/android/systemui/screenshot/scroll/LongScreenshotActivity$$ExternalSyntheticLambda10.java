package com.android.systemui.screenshot.scroll;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LongScreenshotActivity$$ExternalSyntheticLambda10 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ View f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ View f$2;
    public /* synthetic */ View f$3;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View view = this.f$0;
        View view2 = this.f$1;
        View view3 = this.f$2;
        View view4 = this.f$3;
        int i = LongScreenshotActivity.$r8$clinit;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.setAlpha(fFloatValue);
        view2.setAlpha(fFloatValue);
        view3.setAlpha(fFloatValue);
        view4.setAlpha(fFloatValue);
    }
}
