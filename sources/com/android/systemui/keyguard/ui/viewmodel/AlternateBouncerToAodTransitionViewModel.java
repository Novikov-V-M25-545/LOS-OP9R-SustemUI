package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.FromAlternateBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerToAodTransitionViewModel implements DeviceEntryIconTransition {
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 deviceEntryBackgroundViewAlpha;
    public final ChannelFlowTransformLatest deviceEntryParentViewAlpha;
    public final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public AlternateBouncerToAodTransitionViewModel(DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        long j = FromAlternateBouncerTransitionInteractor.TO_AOD_DURATION;
        Edge.Companion companion = Edge.Companion;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM2320setupVtjQ1oo = keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, new Edge.StateToState(KeyguardState.ALTERNATE_BOUNCER, KeyguardState.AOD));
        this.transitionAnimation = flowBuilderM2320setupVtjQ1oo;
        this.deviceEntryBackgroundViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM2320setupVtjQ1oo, j, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 204);
        this.deviceEntryParentViewAlpha = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled, new AlternateBouncerToAodTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public final Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        long j = FromAlternateBouncerTransitionInteractor.TO_AOD_DURATION;
        AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2 alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2 = new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2();
        alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda3 alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda3 = new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda3();
        alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda3.f$0 = ref$FloatRef;
        alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda3.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(this.transitionAnimation, j, alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda2, 0L, alternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda3, null, null, null, null, 244);
    }
}
