package com.android.systemui.biometrics;

import android.animation.ValueAnimator;
import com.android.internal.graphics.ColorUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthRippleView$fadeDwellRipple$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AuthRippleView this$0;

    public /* synthetic */ AuthRippleView$fadeDwellRipple$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                DwellRippleShader dwellRippleShader = this.this$0.dwellShader;
                dwellRippleShader.setColor(ColorUtils.setAlphaComponent(dwellRippleShader.color, ((Integer) valueAnimator.getAnimatedValue()).intValue()));
                this.this$0.invalidate();
                break;
            case 1:
                DwellRippleShader dwellRippleShader2 = this.this$0.dwellShader;
                dwellRippleShader2.setColor(ColorUtils.setAlphaComponent(dwellRippleShader2.color, ((Integer) valueAnimator.getAnimatedValue()).intValue()));
                this.this$0.invalidate();
                break;
            case 2:
                long currentPlayTime = valueAnimator.getCurrentPlayTime();
                this.this$0.dwellShader.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                this.this$0.dwellShader.setTime(currentPlayTime);
                this.this$0.invalidate();
                break;
            case 3:
                long currentPlayTime2 = valueAnimator.getCurrentPlayTime();
                this.this$0.dwellShader.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                this.this$0.dwellShader.setTime(currentPlayTime2);
                this.this$0.invalidate();
                break;
            case 4:
                long currentPlayTime3 = valueAnimator.getCurrentPlayTime();
                this.this$0.dwellShader.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                this.this$0.dwellShader.setTime(currentPlayTime3);
                this.this$0.invalidate();
                break;
            default:
                long currentPlayTime4 = valueAnimator.getCurrentPlayTime();
                this.this$0.rippleShader.setRawProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                this.this$0.rippleShader.setFloatUniform("in_time", currentPlayTime4);
                this.this$0.invalidate();
                break;
        }
    }
}
