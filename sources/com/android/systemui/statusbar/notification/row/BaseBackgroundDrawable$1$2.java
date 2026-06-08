package com.android.systemui.statusbar.notification.row;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BaseBackgroundDrawable$1$2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BaseBackgroundDrawable this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                BaseBackgroundDrawable baseBackgroundDrawable = this.this$0;
                baseBackgroundDrawable.rotationAngle = (fFloatValue * 720.0f) + baseBackgroundDrawable.rotationStart;
                baseBackgroundDrawable.invalidateSelf();
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                BaseBackgroundDrawable baseBackgroundDrawable2 = this.this$0;
                baseBackgroundDrawable2.innerGlowAlpha = (int) ((1 - fFloatValue2) * 255);
                baseBackgroundDrawable2.invalidateSelf();
                break;
        }
    }
}
