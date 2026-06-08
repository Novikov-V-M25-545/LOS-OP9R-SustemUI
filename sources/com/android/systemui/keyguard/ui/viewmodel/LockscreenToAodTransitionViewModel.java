package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockscreenToAodTransitionViewModel implements DeviceEntryIconTransition {
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 deviceEntryBackgroundViewAlpha;
    public final ChannelFlowTransformLatest deviceEntryParentViewAlpha;
    public final SafeFlow lockscreenAlphaOnFold;
    public final PowerInteractor powerInteractor;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 shortcutsAlpha;
    public final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;
    public final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimationOnFold;

    public LockscreenToAodTransitionViewModel(DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, PowerInteractor powerInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        this.powerInteractor = powerInteractor;
        long j = FromLockscreenTransitionInteractor.TO_AOD_DURATION;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardState keyguardState2 = KeyguardState.AOD;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM2320setupVtjQ1oo = keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, new Edge.StateToState(keyguardState, keyguardState2));
        this.transitionAnimation = flowBuilderM2320setupVtjQ1oo;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM2320setupVtjQ1oo2 = keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(FromLockscreenTransitionInteractor.TO_AOD_FOLD_DURATION, new Edge.StateToState(keyguardState, keyguardState2));
        this.transitionAnimationOnFold = flowBuilderM2320setupVtjQ1oo2;
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        this.deviceEntryBackgroundViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM2320setupVtjQ1oo, DurationKt.toDuration(300, durationUnit), new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda3(), new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(0), new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(0), 204);
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM2320setupVtjQ1oo, DurationKt.toDuration(250, durationUnit), new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(1), 0L, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 204);
        this.lockscreenAlphaOnFold = FlowKt.flow(new LockscreenToAodTransitionViewModel$special$$inlined$transform$1(KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM2320setupVtjQ1oo2, DurationKt.toDuration(500, durationUnit), new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0(), DurationKt.toDuration(600, durationUnit), null, null, null, null, null, 248), null, this));
        FlowKt.flow(new LockscreenToAodTransitionViewModel$special$$inlined$transform$2(KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM2320setupVtjQ1oo2, DurationKt.toDuration(1100, durationUnit), new DozingToGoneTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3(), null, null, 220), null, this));
        this.deviceEntryParentViewAlpha = FlowKt.transformLatest(deviceEntryUdfpsInteractor.isUdfpsEnrolledAndEnabled, new LockscreenToAodTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public final Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }

    public final Flow lockscreenAlpha(ViewStateAccessor viewStateAccessor) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = 1.0f;
        int i = Duration.$r8$clinit;
        long duration = DurationKt.toDuration(500, DurationUnit.MILLISECONDS);
        LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda1 lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda1 = new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda1();
        lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda1.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda2 lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda2 = new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda2();
        lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda2.f$0 = ref$FloatRef;
        lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda2.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return FlowKt.flow(new LockscreenToAodTransitionViewModel$lockscreenAlpha$$inlined$transform$1(KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(this.transitionAnimation, duration, lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda1, 0L, lockscreenToAodTransitionViewModel$$ExternalSyntheticLambda2, null, null, null, null, 244), null, this));
    }
}
