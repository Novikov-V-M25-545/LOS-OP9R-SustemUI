package com.android.systemui.keyguard.data.repository;

import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardRepositoryImpl$callback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ KeyguardRepositoryImpl this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        KeyguardRepositoryImpl keyguardRepositoryImpl = this.this$0;
        StateFlowImpl stateFlowImpl = keyguardRepositoryImpl.isKeyguardShowing;
        KeyguardStateController keyguardStateController = keyguardRepositoryImpl.keyguardStateController;
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(((KeyguardStateControllerImpl) keyguardStateController).mShowing, stateFlowImpl, null);
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(((KeyguardStateControllerImpl) keyguardStateController).mOccluded, keyguardRepositoryImpl.isKeyguardOccluded, null);
        StateFlowImpl stateFlowImpl2 = keyguardRepositoryImpl.isKeyguardDismissible;
        Boolean boolValueOf = Boolean.valueOf(keyguardStateController.isUnlocked());
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, boolValueOf);
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onUnlockedChanged() {
        KeyguardRepositoryImpl keyguardRepositoryImpl = this.this$0;
        StateFlowImpl stateFlowImpl = keyguardRepositoryImpl.hasTrust;
        KeyguardStateController keyguardStateController = keyguardRepositoryImpl.keyguardStateController;
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(((KeyguardStateControllerImpl) keyguardStateController).mCanDismissLockScreen, stateFlowImpl, null);
        StateFlowImpl stateFlowImpl2 = keyguardRepositoryImpl.isKeyguardDismissible;
        Boolean boolValueOf = Boolean.valueOf(keyguardStateController.isUnlocked());
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, boolValueOf);
    }
}
