package com.android.systemui.doze;

import com.android.internal.util.Preconditions;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import dagger.Lazy;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeTriggers$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ DozeTriggers f$0;
    public /* synthetic */ Runnable f$1;
    public /* synthetic */ DozeMachine.State f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DozeTriggers dozeTriggers = this.f$0;
        Runnable runnable = this.f$1;
        DozeMachine.State state = this.f$2;
        boolean z = this.f$3;
        int i = this.f$4;
        Boolean bool = (Boolean) obj;
        DozeServiceHost dozeServiceHost = dozeTriggers.mDozeHost;
        DozeLog dozeLog = dozeTriggers.mDozeLog;
        if (bool != null && bool.booleanValue()) {
            dozeLog.tracePulseDropped("requestPulse - inPocket");
            dozeServiceHost.mPulsePending = false;
            DozeTriggers.runIfNotNull(runnable);
            return;
        }
        boolean z2 = dozeServiceHost.mPulsePending;
        Lazy lazy = dozeServiceHost.mBiometricUnlockControllerLazy;
        dozeServiceHost.mPulsePending = false;
        if (z2 && ((BiometricUnlockController) lazy.get()).mMode != 1 && DozeTriggers.canPulse(state, z)) {
            DozeMachine dozeMachine = dozeTriggers.mMachine;
            Preconditions.checkState(dozeMachine.mQueuedRequests.isEmpty());
            dozeMachine.requestState(DozeMachine.State.DOZE_REQUEST_PULSE, i);
            return;
        }
        if (!z2) {
            dozeLog.tracePulseDropped("continuePulseRequest - pulse no longer pending, pulse was cancelled before it could start transitioning to pulsing state.");
        } else if (((BiometricUnlockController) lazy.get()).mMode == 1) {
            dozeLog.tracePulseDropped("continuePulseRequest - pulsingBlocked");
        } else if (!DozeTriggers.canPulse(state, z)) {
            dozeLog.tracePulseDropped(state, "continuePulseRequest - doze state cannot pulse");
        }
        DozeTriggers.runIfNotNull(runnable);
    }
}
