package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardShowWhileAwakeInteractor {
    public final CoroutineScope backgroundScope;
    public final KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 inLockdown;
    public final KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 keyguardReenabled;
    public final ChannelLimitedFlowMerge showWhileAwakeEvents;
    public final SharedFlowImpl switchedToSecureUserDuringGoingAway;

    public KeyguardShowWhileAwakeInteractor(CoroutineScope coroutineScope, BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl, KeyguardEnabledInteractor keyguardEnabledInteractor, KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor) {
        this.backgroundScope = coroutineScope;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(biometricSettingsRepositoryImpl.isCurrentUserInLockdown);
        int i = 1;
        KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 keyguardShowWhileAwakeInteractor$special$$inlined$map$1 = new KeyguardShowWhileAwakeInteractor$special$$inlined$map$1(i);
        keyguardShowWhileAwakeInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        int i2 = 0;
        KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 keyguardShowWhileAwakeInteractor$special$$inlined$map$12 = new KeyguardShowWhileAwakeInteractor$special$$inlined$map$1(i2);
        keyguardShowWhileAwakeInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = keyguardShowWhileAwakeInteractor$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        this.inLockdown = keyguardShowWhileAwakeInteractor$special$$inlined$map$12;
        ReadonlyStateFlow readonlyStateFlow = keyguardEnabledInteractor.isKeyguardEnabled;
        KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 keyguardShowWhileAwakeInteractor$special$$inlined$map$13 = new KeyguardShowWhileAwakeInteractor$special$$inlined$map$1(2);
        keyguardShowWhileAwakeInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        SafeFlow safeFlowSample = com.android.systemui.util.kotlin.FlowKt.sample(keyguardShowWhileAwakeInteractor$special$$inlined$map$13, keyguardEnabledInteractor.showKeyguardWhenReenabled);
        KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 keyguardShowWhileAwakeInteractor$special$$inlined$map$14 = new KeyguardShowWhileAwakeInteractor$special$$inlined$map$1(3);
        keyguardShowWhileAwakeInteractor$special$$inlined$map$14.$this_unsafeTransform$inlined = safeFlowSample;
        VarHandle.storeStoreFence();
        KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 keyguardShowWhileAwakeInteractor$special$$inlined$map$15 = new KeyguardShowWhileAwakeInteractor$special$$inlined$map$1(4);
        keyguardShowWhileAwakeInteractor$special$$inlined$map$15.$this_unsafeTransform$inlined = keyguardShowWhileAwakeInteractor$special$$inlined$map$14;
        VarHandle.storeStoreFence();
        this.keyguardReenabled = keyguardShowWhileAwakeInteractor$special$$inlined$map$15;
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this.switchedToSecureUserDuringGoingAway = sharedFlowImplMutableSharedFlow$default;
        KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4 keyguardShowWhileAwakeInteractor$special$$inlined$filter$4 = new KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4(i2);
        keyguardShowWhileAwakeInteractor$special$$inlined$filter$4.$this_unsafeTransform$inlined = keyguardShowWhileAwakeInteractor$special$$inlined$map$12;
        keyguardShowWhileAwakeInteractor$special$$inlined$filter$4.$keyguardEnabledInteractor$inlined = keyguardEnabledInteractor;
        VarHandle.storeStoreFence();
        KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 keyguardShowWhileAwakeInteractor$special$$inlined$map$16 = new KeyguardShowWhileAwakeInteractor$special$$inlined$map$1(5);
        keyguardShowWhileAwakeInteractor$special$$inlined$map$16.$this_unsafeTransform$inlined = keyguardShowWhileAwakeInteractor$special$$inlined$filter$4;
        VarHandle.storeStoreFence();
        KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 keyguardShowWhileAwakeInteractor$special$$inlined$map$17 = new KeyguardShowWhileAwakeInteractor$special$$inlined$map$1(6);
        keyguardShowWhileAwakeInteractor$special$$inlined$map$17.$this_unsafeTransform$inlined = keyguardShowWhileAwakeInteractor$special$$inlined$map$15;
        VarHandle.storeStoreFence();
        SharedFlowImpl sharedFlowImpl = keyguardServiceShowLockscreenInteractor.showNowEvents;
        KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4 keyguardShowWhileAwakeInteractor$special$$inlined$filter$42 = new KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4(i);
        keyguardShowWhileAwakeInteractor$special$$inlined$filter$42.$this_unsafeTransform$inlined = sharedFlowImpl;
        keyguardShowWhileAwakeInteractor$special$$inlined$filter$42.$keyguardEnabledInteractor$inlined = keyguardEnabledInteractor;
        VarHandle.storeStoreFence();
        this.showWhileAwakeEvents = FlowKt.merge(keyguardShowWhileAwakeInteractor$special$$inlined$map$16, keyguardShowWhileAwakeInteractor$special$$inlined$map$17, keyguardShowWhileAwakeInteractor$special$$inlined$filter$42, sharedFlowImplMutableSharedFlow$default);
    }
}
