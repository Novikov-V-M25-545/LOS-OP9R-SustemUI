package com.android.systemui.statusbar.phone;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.shade.ShadeExpansionListener;
import com.android.systemui.shade.ShadeSurface;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda6 implements ShadeExpansionListener {
    public /* synthetic */ CentralSurfacesImpl f$0;

    @Override // com.android.systemui.shade.ShadeExpansionListener
    public final void onPanelExpansionChanged(ShadeExpansionChangeEvent shadeExpansionChangeEvent) {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        ShadeSurface shadeSurface = centralSurfacesImpl.mShadeSurface;
        float f = shadeExpansionChangeEvent.fraction;
        boolean z = shadeExpansionChangeEvent.tracking;
        KeyguardViewMediator keyguardViewMediator = centralSurfacesImpl.mKeyguardViewMediator;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) centralSurfacesImpl.mKeyguardStateController;
        if (keyguardStateControllerImpl.mShowing && !centralSurfacesImpl.mStatusBarKeyguardViewManager.primaryBouncerIsOrWillBeShowing() && !keyguardStateControllerImpl.mOccluded && keyguardStateControllerImpl.mCanDismissLockScreen) {
            int i = 0;
            while (true) {
                if (i < keyguardViewMediator.mLastSimStates.size()) {
                    int i2 = keyguardViewMediator.mLastSimStates.get(keyguardViewMediator.mLastSimStates.keyAt(i));
                    int i3 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                    if (i2 == 2 || i2 == 3 || i2 == 7) {
                        break;
                    } else {
                        i++;
                    }
                } else if ((!centralSurfacesImpl.mQsController.getExpanded() || !z) && shadeSurface.getBarState() != 2) {
                    float f2 = 1.0f - f;
                    if (f2 != 0.0f && (z || keyguardViewMediator.isAnimatingBetweenKeyguardAndSurfaceBehindOrWillBe() || centralSurfacesImpl.mKeyguardUnlockAnimationController.willUnlockWithSmartspaceTransition)) {
                        keyguardStateControllerImpl.mDismissAmount = f2;
                        keyguardStateControllerImpl.mDismissingFromTouch = z;
                        keyguardStateControllerImpl.invokeForEachCallback(new KeyguardStateControllerImpl$$ExternalSyntheticLambda0(4));
                    }
                }
            }
        }
        if (f == 0.0f || f == 1.0f) {
            if (centralSurfacesImpl.getNavigationBarView() != null) {
                centralSurfacesImpl.getNavigationBarView().updateSlippery();
            }
            if (shadeSurface != null) {
                shadeSurface.updateSystemUiStateFlags();
            }
        }
    }
}
