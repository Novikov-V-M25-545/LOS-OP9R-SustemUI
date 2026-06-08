package com.android.systemui.statusbar.notification.row;

import android.animation.ValueAnimator;
import com.android.systemui.statusbar.notification.NotificationUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ActivatableNotificationView$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ActivatableNotificationView f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ActivatableNotificationView activatableNotificationView = this.f$0;
        activatableNotificationView.setBackgroundTintColor(NotificationUtils.interpolateColors(activatableNotificationView.mStartTint, valueAnimator.getAnimatedFraction(), activatableNotificationView.mTargetTint));
    }
}
