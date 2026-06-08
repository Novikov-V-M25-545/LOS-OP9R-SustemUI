package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import java.lang.invoke.VarHandle;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PrimaryBouncerToOccludedTransitionViewModel implements PrimaryBouncerTransition {
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 notificationBlurRadius;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 windowBlurRadius;

    public PrimaryBouncerToOccludedTransitionViewModel(BlurConfig blurConfig, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, ShadeInteractor shadeInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl, HeadsUpManager headsUpManager) {
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(KeyguardState.PRIMARY_BOUNCER, KeyguardState.OCCLUDED, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(FromPrimaryBouncerTransitionInteractor.TO_OCCLUDED_DURATION, Edge.INVALID));
        int i = Duration.$r8$clinit;
        long duration = DurationKt.toDuration(1, DurationUnit.MILLISECONDS);
        PrimaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0 primaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0 = new PrimaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0();
        primaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0.f$0 = shadeModeInteractorImpl;
        primaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0.f$1 = shadeInteractor;
        primaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0.f$2 = headsUpManager;
        primaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0.f$3 = blurConfig;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, duration, primaryBouncerToOccludedTransitionViewModel$$ExternalSyntheticLambda0, null, null, 252);
        this.notificationBlurRadius = flowBuilderM.immediatelyTransitionTo(0.0f);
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
