package com.android.systemui.statusbar;

import android.util.MathUtils;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.systemui.plugins.statusbar.StatusBarStateController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShadeDepthController$statusBarStateCallback$1 implements StatusBarStateController.StateListener {
    public /* synthetic */ NotificationShadeDepthController this$0;

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozeAmountChanged(float f, float f2) {
        NotificationShadeDepthController notificationShadeDepthController = this.this$0;
        notificationShadeDepthController.prevDozeAmount = f2;
        float fLerp = 0.0f;
        if (notificationShadeDepthController.wallpaperSupportsAmbientMode) {
            BlurUtils blurUtils = notificationShadeDepthController.blurUtils;
            if (f2 == 0.0f) {
                blurUtils.getClass();
            } else {
                fLerp = MathUtils.lerp(blurUtils.minBlurRadius, blurUtils.maxBlurRadius / 2, f2);
            }
        }
        notificationShadeDepthController.setWakeAndUnlockBlurRadius(fLerp);
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozingChanged(boolean z) {
        NotificationShadeDepthController notificationShadeDepthController = this.this$0;
        if (z) {
            SpringAnimation springAnimation = notificationShadeDepthController.shadeAnimation.springAnimation;
            if (springAnimation.mRunning) {
                springAnimation.skipToEnd();
            }
            SpringAnimation springAnimation2 = notificationShadeDepthController.brightnessMirrorSpring.springAnimation;
            if (springAnimation2.mRunning) {
                springAnimation2.skipToEnd();
            }
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStateChanged(int i) {
        NotificationShadeDepthController notificationShadeDepthController = this.this$0;
        notificationShadeDepthController.updateShadeAnimationBlur(notificationShadeDepthController.prevTracking, notificationShadeDepthController.shadeExpansion, notificationShadeDepthController.prevShadeVelocity, notificationShadeDepthController.prevShadeDirection);
        notificationShadeDepthController.scheduleUpdate();
    }
}
