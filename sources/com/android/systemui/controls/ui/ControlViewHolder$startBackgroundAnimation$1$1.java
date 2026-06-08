package com.android.systemui.controls.ui;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.MathUtils;
import com.android.internal.graphics.ColorUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlViewHolder$startBackgroundAnimation$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ Drawable $clipDrawable;
    public /* synthetic */ int $newBaseColor;
    public /* synthetic */ int $newClipColor;
    public /* synthetic */ float $oldAlpha;
    public /* synthetic */ int $oldBaseColor;
    public /* synthetic */ int $oldClipColor;
    public /* synthetic */ ControlViewHolder this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        int iBlendARGB = ColorUtils.blendARGB(this.$oldClipColor, this.$newClipColor, valueAnimator.getAnimatedFraction());
        int iBlendARGB2 = ColorUtils.blendARGB(this.$oldBaseColor, this.$newBaseColor, valueAnimator.getAnimatedFraction());
        float fLerp = MathUtils.lerp(this.$oldAlpha, 1.0f, valueAnimator.getAnimatedFraction());
        ControlViewHolder controlViewHolder = this.this$0;
        Drawable drawable = this.$clipDrawable;
        controlViewHolder.getClass();
        drawable.setAlpha(iIntValue);
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(iBlendARGB);
        }
        controlViewHolder.baseLayer.setColor(iBlendARGB2);
        controlViewHolder.layout.setAlpha(fLerp);
    }
}
