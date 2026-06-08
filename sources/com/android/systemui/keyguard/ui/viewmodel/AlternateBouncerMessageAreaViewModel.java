package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerMessageAreaViewModel {
    public final AlternateBouncerMessageAreaViewModel$special$$inlined$map$2 faceMessage;
    public final AlternateBouncerMessageAreaViewModel$special$$inlined$map$2 fingerprintMessage;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 fingerprintMessageWithTimestamp;
    public final ChannelFlowTransformLatest message;

    public AlternateBouncerMessageAreaViewModel(BiometricMessageInteractor biometricMessageInteractor, AlternateBouncerInteractor alternateBouncerInteractor, SystemClock systemClock) {
        ChannelLimitedFlowMerge channelLimitedFlowMerge = biometricMessageInteractor.fingerprintMessage;
        int i = 0;
        AlternateBouncerMessageAreaViewModel$special$$inlined$filterNot$1 alternateBouncerMessageAreaViewModel$special$$inlined$filterNot$1 = new AlternateBouncerMessageAreaViewModel$special$$inlined$filterNot$1(i);
        alternateBouncerMessageAreaViewModel$special$$inlined$filterNot$1.$this_unsafeTransform$inlined = channelLimitedFlowMerge;
        VarHandle.storeStoreFence();
        AlternateBouncerMessageAreaViewModel$special$$inlined$map$1 alternateBouncerMessageAreaViewModel$special$$inlined$map$1 = new AlternateBouncerMessageAreaViewModel$special$$inlined$map$1(i);
        alternateBouncerMessageAreaViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = alternateBouncerMessageAreaViewModel$special$$inlined$filterNot$1;
        alternateBouncerMessageAreaViewModel$special$$inlined$map$1.$systemClock$inlined = systemClock;
        VarHandle.storeStoreFence();
        AlternateBouncerMessageAreaViewModel$special$$inlined$map$2 alternateBouncerMessageAreaViewModel$special$$inlined$map$2 = new AlternateBouncerMessageAreaViewModel$special$$inlined$map$2(2);
        alternateBouncerMessageAreaViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = alternateBouncerMessageAreaViewModel$special$$inlined$map$1;
        VarHandle.storeStoreFence();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(alternateBouncerMessageAreaViewModel$special$$inlined$map$2, new AlternateBouncerMessageAreaViewModel$fingerprintMessageWithTimestamp$3(2, null));
        this.fingerprintMessageWithTimestamp = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        int i2 = 1;
        AlternateBouncerMessageAreaViewModel$special$$inlined$map$2 alternateBouncerMessageAreaViewModel$special$$inlined$map$22 = new AlternateBouncerMessageAreaViewModel$special$$inlined$map$2(i2);
        alternateBouncerMessageAreaViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        VarHandle.storeStoreFence();
        AlternateBouncerMessageAreaViewModel$special$$inlined$map$2 alternateBouncerMessageAreaViewModel$special$$inlined$map$23 = new AlternateBouncerMessageAreaViewModel$special$$inlined$map$2(i);
        alternateBouncerMessageAreaViewModel$special$$inlined$map$23.$this_unsafeTransform$inlined = alternateBouncerMessageAreaViewModel$special$$inlined$map$22;
        VarHandle.storeStoreFence();
        this.fingerprintMessage = alternateBouncerMessageAreaViewModel$special$$inlined$map$23;
        ChannelLimitedFlowMerge channelLimitedFlowMerge2 = biometricMessageInteractor.faceMessage;
        AlternateBouncerMessageAreaViewModel$special$$inlined$filterNot$1 alternateBouncerMessageAreaViewModel$special$$inlined$filterNot$12 = new AlternateBouncerMessageAreaViewModel$special$$inlined$filterNot$1(i2);
        alternateBouncerMessageAreaViewModel$special$$inlined$filterNot$12.$this_unsafeTransform$inlined = channelLimitedFlowMerge2;
        VarHandle.storeStoreFence();
        SafeFlow safeFlowSample = com.android.systemui.util.kotlin.FlowKt.sample(alternateBouncerMessageAreaViewModel$special$$inlined$filterNot$12, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, AlternateBouncerMessageAreaViewModel$faceMessage$4.INSTANCE);
        AlternateBouncerMessageAreaViewModel$special$$inlined$map$1 alternateBouncerMessageAreaViewModel$special$$inlined$map$12 = new AlternateBouncerMessageAreaViewModel$special$$inlined$map$1(i2);
        alternateBouncerMessageAreaViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = safeFlowSample;
        alternateBouncerMessageAreaViewModel$special$$inlined$map$12.$systemClock$inlined = systemClock;
        VarHandle.storeStoreFence();
        AlternateBouncerMessageAreaViewModel$special$$inlined$map$2 alternateBouncerMessageAreaViewModel$special$$inlined$map$24 = new AlternateBouncerMessageAreaViewModel$special$$inlined$map$2(3);
        alternateBouncerMessageAreaViewModel$special$$inlined$map$24.$this_unsafeTransform$inlined = alternateBouncerMessageAreaViewModel$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        this.faceMessage = alternateBouncerMessageAreaViewModel$special$$inlined$map$24;
        this.message = FlowKt.transformLatest(alternateBouncerInteractor.isVisible, new AlternateBouncerMessageAreaViewModel$special$$inlined$flatMapLatest$1(null, this));
    }
}
