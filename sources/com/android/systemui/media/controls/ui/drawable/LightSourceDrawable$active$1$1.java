package com.android.systemui.media.controls.ui.drawable;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LightSourceDrawable$active$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LightSourceDrawable this$0;

    public /* synthetic */ LightSourceDrawable$active$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.rippleData.alpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                this.this$0.invalidateSelf();
                break;
            case 1:
                this.this$0.rippleData.alpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                this.this$0.invalidateSelf();
                break;
            default:
                this.this$0.rippleData.progress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                this.this$0.invalidateSelf();
                break;
        }
    }
}
