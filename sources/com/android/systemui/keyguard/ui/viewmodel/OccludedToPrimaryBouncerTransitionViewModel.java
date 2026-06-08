package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.FromOccludedTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import java.lang.invoke.VarHandle;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OccludedToPrimaryBouncerTransitionViewModel implements PrimaryBouncerTransition {
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 lockscreenAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 notificationBlurRadius;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 windowBlurRadius;

    public OccludedToPrimaryBouncerTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, BlurConfig blurConfig) {
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(KeyguardState.OCCLUDED, KeyguardState.PRIMARY_BOUNCER, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(FromOccludedTransitionInteractor.TO_PRIMARY_BOUNCER_DURATION, Edge.INVALID));
        this.lockscreenAlpha = flowBuilderM.immediatelyTransitionTo(0.0f);
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(1, durationUnit);
        OccludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 occludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 = new OccludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0(0);
        occludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0.f$0 = blurConfig;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, duration, occludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0, null, null, 252);
        long duration2 = DurationKt.toDuration(1, durationUnit);
        OccludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 occludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda02 = new OccludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0(1);
        occludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda02.f$0 = blurConfig;
        VarHandle.storeStoreFence();
        this.notificationBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, duration2, occludedToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda02, null, null, 252);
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
