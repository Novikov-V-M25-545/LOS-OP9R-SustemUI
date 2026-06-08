package com.android.systemui.shade;

import android.animation.ValueAnimator;
import android.util.MathUtils;
import android.view.animation.PathInterpolator;
import com.android.app.animation.Interpolators;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda29 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ NotificationPanelViewController f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ ValueAnimator f$4;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        NotificationPanelViewController notificationPanelViewController = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        float f3 = this.f$3;
        ValueAnimator valueAnimator2 = this.f$4;
        if (f > 0.0f || (f2 == 0.0f && f3 != 0.0f)) {
            float fLerp = MathUtils.lerp(f3, notificationPanelViewController.mPanelFlingOvershootAmount * f, ((PathInterpolator) Interpolators.FAST_OUT_SLOW_IN).getInterpolation(valueAnimator2.getAnimatedFraction()));
            notificationPanelViewController.mLastGesturedOverExpansion = -1.0f;
            notificationPanelViewController.setOverExpansion(fLerp);
        }
        notificationPanelViewController.setExpandedHeightInternal(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
