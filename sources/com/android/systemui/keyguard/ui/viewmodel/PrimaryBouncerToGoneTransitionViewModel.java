package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.transitions.PrimaryBouncerTransition;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PrimaryBouncerToGoneTransitionViewModel implements PrimaryBouncerTransition {
    public final BlurConfig blurConfig;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 bouncerAlpha;
    public boolean leaveShadeOpen;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 lockscreenAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 notificationBlurRadius;
    public final PrimaryBouncerInteractor primaryBouncerInteractor;
    public final ChannelFlowTransformLatest scrimAlpha;
    public final Flow showAllNotifications;
    public final StatusBarStateControllerImpl statusBarStateController;
    public final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    public boolean willRunDismissFromKeyguard;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 windowBlurRadius;

    public PrimaryBouncerToGoneTransitionViewModel(BlurConfig blurConfig, StatusBarStateControllerImpl statusBarStateControllerImpl, PrimaryBouncerInteractor primaryBouncerInteractor, BouncerToGoneFlows bouncerToGoneFlows, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        this.blurConfig = blurConfig;
        this.statusBarStateController = statusBarStateControllerImpl;
        this.primaryBouncerInteractor = primaryBouncerInteractor;
        long j = FromPrimaryBouncerTransitionInteractor.TO_GONE_DURATION;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM2320setupVtjQ1oo = keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, Edge.INVALID);
        KeyguardState keyguardState = KeyguardState.PRIMARY_BOUNCER;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(keyguardState, KeyguardState.GONE, flowBuilderM2320setupVtjQ1oo);
        this.transitionAnimation = flowBuilderM;
        this.showAllNotifications = bouncerToGoneFlows.m2328showAllNotificationsVtjQ1oo(j, keyguardState);
        PrimaryBouncerToGoneTransitionViewModel$bouncerAlpha$2 primaryBouncerToGoneTransitionViewModel$bouncerAlpha$2 = new PrimaryBouncerToGoneTransitionViewModel$bouncerAlpha$2(0, primaryBouncerInteractor, PrimaryBouncerInteractor.class, "willRunDismissFromKeyguard", "willRunDismissFromKeyguard()Z", 0);
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.transitionAnimation;
        long j2 = FromPrimaryBouncerTransitionInteractor.TO_GONE_SHORT_DURATION;
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0(2);
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1(1);
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$0 = this;
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$1 = primaryBouncerToGoneTransitionViewModel$bouncerAlpha$2;
        VarHandle.storeStoreFence();
        this.bouncerAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilder, j2, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0, 0L, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1, null, null, null, null, 244);
        PrimaryBouncerToGoneTransitionViewModel$lockscreenAlpha$2 primaryBouncerToGoneTransitionViewModel$lockscreenAlpha$2 = new PrimaryBouncerToGoneTransitionViewModel$lockscreenAlpha$2(0, primaryBouncerInteractor, PrimaryBouncerInteractor.class, "willRunDismissFromKeyguard", "willRunDismissFromKeyguard()Z", 0);
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder2 = this.transitionAnimation;
        int i = Duration.$r8$clinit;
        long duration = DurationKt.toDuration(50, DurationUnit.MILLISECONDS);
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda02 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0(0);
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda12 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1(0);
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda12.f$0 = this;
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda12.f$1 = primaryBouncerToGoneTransitionViewModel$lockscreenAlpha$2;
        VarHandle.storeStoreFence();
        this.lockscreenAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilder2, duration, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda02, 0L, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda12, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 212);
        long j3 = FromPrimaryBouncerTransitionInteractor.TO_GONE_SHORT_DURATION;
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda03 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda0(1);
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3 primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3 = new PrimaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3();
        primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, j3, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda03, 0L, primaryBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3, null, null, null, null, 244);
        this.notificationBlurRadius = flowBuilderM.immediatelyTransitionTo(0.0f);
        this.scrimAlpha = bouncerToGoneFlows.m2327createScrimAlphaFlowKLykuaI(j, keyguardState, new BouncerToGoneFlows$scrimAlpha$2(0, bouncerToGoneFlows.primaryBouncerInteractor, PrimaryBouncerInteractor.class, "willRunDismissFromKeyguard", "willRunDismissFromKeyguard()Z", 0));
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
