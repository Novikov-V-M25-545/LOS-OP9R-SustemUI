package com.android.systemui.statusbar.phone;

import android.content.Context;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.ScrimAlpha;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.shade.ui.ShadeColors;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.R;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrimController$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrimController f$0;

    public /* synthetic */ ScrimController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ScrimController scrimController = this.f$0;
        switch (i) {
            case 0:
                TransitionStep transitionStep = (TransitionStep) obj;
                scrimController.getClass();
                float f = ScrimState.KEYGUARD.mBehindAlpha;
                float f2 = transitionStep.value;
                KeyguardState keyguardState = transitionStep.to;
                if (keyguardState == KeyguardState.LOCKSCREEN) {
                    scrimController.mBehindAlpha = f * f2;
                } else if (keyguardState == KeyguardState.GLANCEABLE_HUB) {
                    scrimController.mBehindAlpha = (1.0f - f2) * f;
                }
                scrimController.mScrimBehind.setViewAlpha(scrimController.mBehindAlpha);
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                scrimController.getClass();
                ScrimController.debugLog$1("blur support changed to " + zBooleanValue + " for current scrim state: " + scrimController.mState.name());
                scrimController.updateThemeColors();
                ScrimState[] scrimStateArrValues = ScrimState.values();
                int length = scrimStateArrValues.length;
                for (int i2 = 0; i2 < length; i2++) {
                    scrimStateArrValues[i2].setDefaultScrimAlpha(scrimController.getDefaultScrimAlpha());
                }
                ScrimState scrimState = ScrimState.BOUNCER_SCRIMMED;
                if (zBooleanValue) {
                    scrimState.mNotifBlurRadius = scrimController.mBlurConfig.maxBlurRadiusPx;
                } else {
                    scrimState.mNotifBlurRadius = 0.0f;
                }
                for (ScrimState scrimState2 : ScrimState.values()) {
                    Context context = scrimController.mContext;
                    scrimState2.setNotificationScrimColor(scrimController.isBlurCurrentlySupported() ? ColorUtils.setAlphaComponent(context.getColor(R.color.notification_scrim_base), 127) : context.getColor(R.color.notification_scrim_fallback));
                    scrimState2.setShadePanelColor(ShadeColors.shadePanel(scrimController.mContext, scrimController.isBlurCurrentlySupported(), true));
                }
                scrimController.applyAndDispatchState();
                break;
            case 2:
                ScrimAlpha scrimAlpha = (ScrimAlpha) obj;
                scrimAlpha.getClass();
                scrimController.mInFrontAlpha = 0.0f;
                scrimController.mScrimInFront.setViewAlpha(0.0f);
                float f3 = scrimAlpha.notificationsAlpha;
                scrimController.mNotificationsAlpha = f3;
                scrimController.mNotificationsScrim.setViewAlpha(f3);
                float f4 = scrimAlpha.behindAlpha;
                scrimController.mBehindAlpha = f4;
                scrimController.mScrimBehind.setViewAlpha(f4);
                break;
            case 3:
                scrimController.getClass();
                TransitionState transitionState = ((TransitionStep) obj).transitionState;
                if (transitionState == TransitionState.FINISHED || transitionState == TransitionState.CANCELED) {
                    scrimController.dispatchScrimsVisible();
                    scrimController.dispatchBackScrimState(scrimController.mScrimBehind.mViewAlpha);
                }
                break;
            case 4:
                scrimController.getClass();
                float f5 = ((ScrimAlpha) obj).behindAlpha;
                scrimController.mBehindAlpha = f5;
                scrimController.mScrimBehind.setViewAlpha(f5);
                break;
            default:
                scrimController.getClass();
                TransitionState transitionState2 = ((TransitionStep) obj).transitionState;
                scrimController.mIsBouncerToGoneTransitionRunning = transitionState2 == TransitionState.RUNNING;
                if (transitionState2 == TransitionState.STARTED) {
                    scrimController.mExpansionAffectsAlpha = false;
                    scrimController.internalTransitionTo(null, ScrimState.UNLOCKED);
                }
                if (transitionState2 == TransitionState.FINISHED || transitionState2 == TransitionState.CANCELED) {
                    scrimController.mExpansionAffectsAlpha = true;
                    if (((KeyguardStateControllerImpl) scrimController.mKeyguardStateController).mKeyguardFadingAway) {
                        scrimController.mStatusBarKeyguardViewManager.onKeyguardFadedAway();
                    }
                    scrimController.dispatchScrimsVisible();
                    scrimController.dispatchBackScrimState(scrimController.mScrimBehind.mViewAlpha);
                }
                break;
        }
    }
}
