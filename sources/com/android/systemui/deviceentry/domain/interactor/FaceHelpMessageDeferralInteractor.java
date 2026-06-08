package com.android.systemui.deviceentry.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.biometrics.FaceHelpMessageDeferral;
import com.android.systemui.biometrics.FaceHelpMessageDeferralFactory;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceHelpMessageDeferralInteractor {
    public final DeviceEntryBiometricSettingsInteractor biometricSettingsInteractor;
    public final FaceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1 faceAcquired;
    public final FaceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1 faceHelp;
    public final FaceHelpMessageDeferral faceHelpMessageDeferral;

    public FaceHelpMessageDeferralInteractor(CoroutineScope coroutineScope, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor, FaceHelpMessageDeferralFactory faceHelpMessageDeferralFactory) {
        this.biometricSettingsInteractor = deviceEntryBiometricSettingsInteractor;
        this.faceHelpMessageDeferral = faceHelpMessageDeferralFactory.create();
        Flow authenticationStatus = deviceEntryFaceAuthInteractor.getAuthenticationStatus();
        FaceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1 faceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1 = new FaceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1(0);
        faceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1.$this_unsafeTransform$inlined = authenticationStatus;
        VarHandle.storeStoreFence();
        this.faceAcquired = faceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1;
        Flow authenticationStatus2 = deviceEntryFaceAuthInteractor.getAuthenticationStatus();
        FaceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1 faceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$12 = new FaceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$1(1);
        faceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$12.$this_unsafeTransform$inlined = authenticationStatus2;
        VarHandle.storeStoreFence();
        this.faceHelp = faceHelpMessageDeferralInteractor$special$$inlined$filterIsInstance$12;
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new FaceHelpMessageDeferralInteractor$startUpdatingFaceHelpMessageDeferral$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new FaceHelpMessageDeferralInteractor$startUpdatingFaceHelpMessageDeferral$2(this, null), 7);
    }
}
