package com.android.systemui.keyguard.ui.viewmodel;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3;
import com.android.systemui.keyguard.domain.interactor.FromAodTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AodToLockscreenTransitionViewModel implements DeviceEntryIconTransition {
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 deviceEntryBackgroundViewAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 deviceEntryParentViewAlpha;
    public boolean isShadeExpanded;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 notificationAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 shortcutsAlpha;
    public final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public AodToLockscreenTransitionViewModel(ShadeInteractor shadeInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        long j = FromAodTransitionInteractor.TO_LOCKSCREEN_DURATION;
        Edge.Companion companion = Edge.Companion;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM2320setupVtjQ1oo = keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, new Edge.StateToState(KeyguardState.AOD, KeyguardState.LOCKSCREEN));
        this.transitionAnimation = flowBuilderM2320setupVtjQ1oo;
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(500, durationUnit);
        AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(3);
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3(1);
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3.f$0 = this;
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3.f$1 = shadeInteractor;
        VarHandle.storeStoreFence();
        this.notificationAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM2320setupVtjQ1oo, duration, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0, 0L, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3, null, null, null, null, 244);
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM2320setupVtjQ1oo, DurationKt.toDuration(167, durationUnit), new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0(), DurationKt.toDuration(67, durationUnit), null, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, null, 232);
        this.deviceEntryBackgroundViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilderM2320setupVtjQ1oo, DurationKt.toDuration(250, durationUnit), new AodToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda0(), 0L, null, new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3(), new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3(), null, null, 204);
        this.deviceEntryParentViewAlpha = flowBuilderM2320setupVtjQ1oo.immediatelyTransitionTo(1.0f);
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
        AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0(1);
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0.f$0 = ref$FloatRef;
        VarHandle.storeStoreFence();
        AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3 aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3 = new AodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3(0);
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3.f$0 = ref$FloatRef;
        aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3.f$1 = viewStateAccessor;
        VarHandle.storeStoreFence();
        return KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(this.transitionAnimation, duration, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda0, 0L, aodToLockscreenTransitionViewModel$$ExternalSyntheticLambda3, null, null, null, null, 244);
    }
}
