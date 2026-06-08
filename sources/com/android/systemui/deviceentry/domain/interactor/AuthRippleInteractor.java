package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthRippleInteractor {
    public final ChannelLimitedFlowMerge showUnlockRipple;
    public final SafeFlow showUnlockRippleFromBiometricUnlock;
    public final ChannelFlowTransformLatest showUnlockRippleFromDeviceEntryIcon;
    public final AuthRippleInteractor$special$$inlined$map$2 successfulEntryFromDeviceEntryIcon;

    public AuthRippleInteractor(DeviceEntrySourceInteractor deviceEntrySourceInteractor, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, KeyguardInteractor keyguardInteractor) {
        SharedFlowImpl sharedFlowImpl = deviceEntrySourceInteractor.attemptEnterDeviceFromDeviceEntryIcon;
        AuthRippleInteractor$special$$inlined$map$1 authRippleInteractor$special$$inlined$map$1 = new AuthRippleInteractor$special$$inlined$map$1();
        authRippleInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = sharedFlowImpl;
        authRippleInteractor$special$$inlined$map$1.$keyguardInteractor$inlined = keyguardInteractor;
        VarHandle.storeStoreFence();
        AuthRippleInteractor$special$$inlined$map$2 authRippleInteractor$special$$inlined$map$2 = new AuthRippleInteractor$special$$inlined$map$2(2);
        authRippleInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = authRippleInteractor$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        AuthRippleInteractor$special$$inlined$map$2 authRippleInteractor$special$$inlined$map$22 = new AuthRippleInteractor$special$$inlined$map$2(0);
        authRippleInteractor$special$$inlined$map$22.$this_unsafeTransform$inlined = authRippleInteractor$special$$inlined$map$2;
        VarHandle.storeStoreFence();
        this.successfulEntryFromDeviceEntryIcon = authRippleInteractor$special$$inlined$map$22;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsSupported, new AuthRippleInteractor$special$$inlined$flatMapLatest$1(null, this));
        this.showUnlockRippleFromDeviceEntryIcon = channelFlowTransformLatestTransformLatest;
        SafeFlow safeFlow = deviceEntrySourceInteractor.deviceEntryFromBiometricSource;
        this.showUnlockRippleFromBiometricUnlock = safeFlow;
        this.showUnlockRipple = FlowKt.merge(channelFlowTransformLatestTransformLatest, safeFlow);
    }
}
