package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.keyguard.domain.interactor.FromAlternateBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.scene.shared.model.Overlays;
import java.lang.invoke.VarHandle;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerToPrimaryBouncerTransitionViewModel implements DeviceEntryIconTransition, PrimaryBouncerTransition {
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 alphaFlow;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 deviceEntryParentViewAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 lockscreenAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 notificationAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 notificationBlurRadius;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 windowBlurRadius;

    public AlternateBouncerToPrimaryBouncerTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, BlurConfig blurConfig) {
        long j = FromAlternateBouncerTransitionInteractor.TO_PRIMARY_BOUNCER_DURATION;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.ALTERNATE_BOUNCER;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(keyguardState, KeyguardState.PRIMARY_BOUNCER, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, Edge.Companion.m2319create((ContentKey) Overlays.Bouncer, keyguardState)));
        this.alphaFlow = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, j, new AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, null, null, null, null, 252);
        this.lockscreenAlpha = flowBuilderM.immediatelyTransitionTo(0.0f);
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        this.notificationAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, DurationKt.toDuration(1, durationUnit), new AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 252);
        long duration = DurationKt.toDuration(1, durationUnit);
        AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda2 alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda2 = new AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda2();
        alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda2.f$0 = blurConfig;
        VarHandle.storeStoreFence();
        this.notificationBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, duration, alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda2, null, null, 252);
        this.deviceEntryParentViewAlpha = flowBuilderM.immediatelyTransitionTo(0.0f);
        AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3 alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3 = new AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3();
        alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3.f$0 = blurConfig;
        alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3.f$1 = this;
        VarHandle.storeStoreFence();
        AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda4 alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda4 = new AlternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda4();
        alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda4.f$0 = blurConfig;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, j, alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda3, null, alternateBouncerToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda4, 220);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public final Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public final Flow getNotificationBlurRadius() {
        return this.notificationBlurRadius;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition
    public final Flow getWindowBlurRadius() {
        return this.windowBlurRadius;
    }
}
