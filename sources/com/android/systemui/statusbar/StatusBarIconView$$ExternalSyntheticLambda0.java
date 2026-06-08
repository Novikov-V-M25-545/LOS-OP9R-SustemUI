package com.android.systemui.statusbar;

import android.animation.ValueAnimator;
import com.android.systemui.statusbar.notification.NotificationUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarIconView$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ StatusBarIconView f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        StatusBarIconView statusBarIconView = this.f$0;
        statusBarIconView.mCurrentSetColor = NotificationUtils.interpolateColors(statusBarIconView.mAnimationStartColor, valueAnimator.getAnimatedFraction(), statusBarIconView.mIconColor);
        statusBarIconView.updateIconColor();
    }
}
