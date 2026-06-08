package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor;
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
public final class LockscreenToPrimaryBouncerTransitionViewModel implements DeviceEntryIconTransition, PrimaryBouncerTransition {
    public final LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 alphaForAnimationStep;
    public final BlurConfig blurConfig;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 deviceEntryParentViewAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 lockscreenAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 notificationAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 notificationBlurRadius;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 shortcutsAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 windowBlurRadius;

    public LockscreenToPrimaryBouncerTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, BlurConfig blurConfig) {
        this.blurConfig = blurConfig;
        long j = FromLockscreenTransitionInteractor.TO_PRIMARY_BOUNCER_DURATION;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(keyguardState, KeyguardState.PRIMARY_BOUNCER, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, Edge.Companion.m2319create((ContentKey) Overlays.Bouncer, keyguardState)));
        LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0 = new LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0(0);
        this.alphaForAnimationStep = lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0;
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM, DurationKt.toDuration(200, durationUnit), lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0, 0L, null, null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 220);
        this.shortcutsAlpha = keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default;
        this.lockscreenAlpha = keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default;
        long duration = DurationKt.toDuration(200, durationUnit);
        LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1 lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1 = new LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1(0);
        lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.notificationAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, duration, lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1, null, new LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda0(1), 220);
        long duration2 = DurationKt.toDuration(1, durationUnit);
        LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1 lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda12 = new LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1(1);
        lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.notificationBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, duration2, lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda12, null, null, 252);
        this.deviceEntryParentViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, DurationKt.toDuration(250, durationUnit), new LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda4(), null, new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(0), 220);
        LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1 lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda13 = new LockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda1(2);
        lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        this.windowBlurRadius = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, j, lockscreenToPrimaryBouncerTransitionViewModel$$ExternalSyntheticLambda13, null, null, 252);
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
