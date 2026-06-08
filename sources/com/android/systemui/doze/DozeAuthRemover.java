package com.android.systemui.doze;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeAuthRemover implements DozeMachine.Part {
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public SelectedUserInteractor mSelectedUserInteractor;

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void transitionTo(DozeMachine.State state, DozeMachine.State state2) {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if ((state2 == DozeMachine.State.DOZE || state2 == DozeMachine.State.DOZE_AOD) && keyguardUpdateMonitor.getUserUnlockedWithBiometric(this.mSelectedUserInteractor.getSelectedUserId())) {
            keyguardUpdateMonitor.clearFingerprintRecognized(-10000);
        }
    }
}
