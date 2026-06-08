package com.android.systemui.shade;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationPanelViewController$$ExternalSyntheticLambda32 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ NotificationPanelViewController f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        NotificationPanelViewController notificationPanelViewController = this.f$0;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        notificationPanelViewController.mLastGesturedOverExpansion = -1.0f;
        notificationPanelViewController.setOverExpansion(fFloatValue);
    }
}
