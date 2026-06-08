package com.android.systemui.statusbar.notification.row;

import android.animation.ValueAnimator;
import android.view.Choreographer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ActivatableNotificationView$$ExternalSyntheticLambda2 implements Choreographer.FrameCallback {
    public /* synthetic */ ActivatableNotificationView f$0;
    public /* synthetic */ ValueAnimator f$1;
    public /* synthetic */ boolean f$2;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        ActivatableNotificationView activatableNotificationView = this.f$0;
        ValueAnimator valueAnimator = this.f$1;
        boolean z = this.f$2;
        ValueAnimator valueAnimator2 = activatableNotificationView.mAppearAnimator;
        if (valueAnimator2 == valueAnimator) {
            valueAnimator2.start();
        } else {
            activatableNotificationView.onAppearAnimationSkipped(z);
        }
    }
}
