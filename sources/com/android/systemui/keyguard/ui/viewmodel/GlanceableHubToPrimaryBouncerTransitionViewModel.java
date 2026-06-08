package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.domain.interactor.FromGlanceableHubTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlanceableHubToPrimaryBouncerTransitionViewModel implements PrimaryBouncerTransition {
    public final BlurConfig blurConfig;
    public final CommunalSceneInteractor communalSceneInteractor;
    public final CommunalSettingsInteractor communalSettingsInteractor;
    public final KeyguardStateController keyguardStateController;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 notificationBlurRadius;
    public final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    public final ChannelFlowTransformLatest windowBlurRadius;

    public GlanceableHubToPrimaryBouncerTransitionViewModel(BlurConfig blurConfig, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, CommunalSettingsInteractor communalSettingsInteractor, CommunalSceneInteractor communalSceneInteractor, KeyguardStateController keyguardStateController) {
        this.blurConfig = blurConfig;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.keyguardStateController = keyguardStateController;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(KeyguardState.GLANCEABLE_HUB, KeyguardState.PRIMARY_BOUNCER, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(FromGlanceableHubTransitionInteractor.TO_BOUNCER_DURATION, Edge.INVALID));
        this.transitionAnimation = flowBuilderM;
        Flow flow = communalSettingsInteractor.communalBackground;
        GlanceableHubToPrimaryBouncerTransitionViewModel$special$$inlined$filter$1 glanceableHubToPrimaryBouncerTransitionViewModel$special$$inlined$filter$1 = new GlanceableHubToPrimaryBouncerTransitionViewModel$special$$inlined$filter$1();
        glanceableHubToPrimaryBouncerTransitionViewModel$special$$inlined$filter$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = FlowKt.transformLatest(glanceableHubToPrimaryBouncerTransitionViewModel$special$$inlined$filter$1, new GlanceableHubToPrimaryBouncerTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
        GlanceableHubToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 glanceableHubToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 = new GlanceableHubToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0();
        glanceableHubToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.notificationBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, 0L, glanceableHubToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0, null, null, 253);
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
