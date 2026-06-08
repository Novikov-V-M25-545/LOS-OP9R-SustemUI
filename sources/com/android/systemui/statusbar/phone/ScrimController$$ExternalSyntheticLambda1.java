package com.android.systemui.statusbar.phone;

import android.animation.ValueAnimator;
import android.util.MathUtils;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.scrim.ScrimView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrimController$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ScrimController f$0;
    public /* synthetic */ ScrimView f$1;
    public /* synthetic */ int f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ScrimController scrimController = this.f$0;
        ScrimView scrimView = this.f$1;
        int i = this.f$2;
        float fFloatValue = ((Float) scrimView.getTag(ScrimController.TAG_START_ALPHA)).floatValue();
        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int currentScrimTint = scrimController.getCurrentScrimTint(scrimView);
        scrimController.updateScrimColor(scrimView, ColorUtils.blendARGB(i, currentScrimTint, fFloatValue2), MathUtils.constrain(MathUtils.lerp(fFloatValue, scrimController.getCurrentScrimAlpha(scrimView), fFloatValue2), 0.0f, 1.0f));
        scrimController.dispatchScrimsVisible();
    }
}
