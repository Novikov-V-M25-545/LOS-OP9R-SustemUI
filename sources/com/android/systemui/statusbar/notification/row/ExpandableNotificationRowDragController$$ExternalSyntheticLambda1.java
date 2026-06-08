package com.android.systemui.statusbar.notification.row;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExpandableNotificationRowDragController$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SurfaceControl.Transaction f$0;
    public /* synthetic */ SurfaceControl f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SurfaceControl.Transaction transaction = this.f$0;
        transaction.setAlpha(this.f$1, 1.0f - valueAnimator.getAnimatedFraction());
        transaction.apply();
    }
}
