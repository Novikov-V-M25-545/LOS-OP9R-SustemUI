package com.android.systemui.statusbar.notification.row;

import android.animation.ValueAnimator;
import android.util.MathUtils;
import com.android.systemui.statusbar.notification.row.ExpandableView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ActivatableNotificationView$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ActivatableNotificationView f$0;
    public /* synthetic */ ExpandableView.ClipSide f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ActivatableNotificationView activatableNotificationView = this.f$0;
        ExpandableView.ClipSide clipSide = this.f$1;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        activatableNotificationView.mAppearAnimationFraction = fFloatValue;
        activatableNotificationView.setContentAlpha$1(activatableNotificationView.mCurrentAppearInterpolator.getInterpolation((MathUtils.constrain(fFloatValue, 0.55f, 1.0f) - 0.55f) / 0.45f));
        activatableNotificationView.updateAppearRect(clipSide, activatableNotificationView.getWidth(), activatableNotificationView.mActualHeight);
        activatableNotificationView.invalidate();
    }
}
