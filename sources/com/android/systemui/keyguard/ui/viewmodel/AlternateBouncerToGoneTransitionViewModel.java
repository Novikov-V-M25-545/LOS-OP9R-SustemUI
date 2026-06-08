package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.keyguard.domain.interactor.FromAlternateBouncerTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerToGoneTransitionViewModel implements DeviceEntryIconTransition {
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 deviceEntryParentViewAlpha;
    public final ChannelFlowTransformLatest scrimAlpha;
    public final Flow showAllNotifications;
    public final StatusBarStateControllerImpl statusBarStateController;
    public final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public AlternateBouncerToGoneTransitionViewModel(BouncerToGoneFlows bouncerToGoneFlows, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, StatusBarStateControllerImpl statusBarStateControllerImpl) {
        this.statusBarStateController = statusBarStateControllerImpl;
        long j = FromAlternateBouncerTransitionInteractor.TO_GONE_DURATION;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.ALTERNATE_BOUNCER;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(keyguardState, KeyguardState.GONE, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, Edge.Companion.m2319create((ContentKey) Scenes.Gone, keyguardState)));
        this.transitionAnimation = flowBuilderM;
        this.showAllNotifications = bouncerToGoneFlows.m2328showAllNotificationsVtjQ1oo(j, keyguardState);
        this.scrimAlpha = bouncerToGoneFlows.m2327createScrimAlphaFlowKLykuaI(j, keyguardState, new BouncerToGoneFlows$scrimAlpha$2(0, bouncerToGoneFlows.primaryBouncerInteractor, PrimaryBouncerInteractor.class, "willRunDismissFromKeyguard", "willRunDismissFromKeyguard()Z", 0));
        this.deviceEntryParentViewAlpha = flowBuilderM.immediatelyTransitionTo(0.0f);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public final Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        int i = Duration.$r8$clinit;
        long duration = DurationKt.toDuration(200, DurationUnit.MILLISECONDS);
        AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1 alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1 = new AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1();
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda2 alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda2 = new AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda2();
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda2.f$0 = ref$FloatRef;
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda2.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3 alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3 = new AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3();
        alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(this.transitionAnimation, duration, alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda1, 0L, alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda2, alternateBouncerToGoneTransitionViewModel$$ExternalSyntheticLambda3, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 196);
    }
}
