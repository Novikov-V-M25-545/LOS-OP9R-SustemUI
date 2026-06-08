package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockscreenToOccludedTransitionViewModel implements DeviceEntryIconTransition {
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 deviceEntryParentViewAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 lockscreenAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 shortcutsAlpha;
    public final KeyguardTransitionAnimationFlow.FlowBuilder transitionAnimation;

    public LockscreenToOccludedTransitionViewModel(ConfigurationInteractor configurationInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        long j = FromLockscreenTransitionInteractor.TO_OCCLUDED_DURATION;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(keyguardState, KeyguardState.OCCLUDED, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, Edge.Companion.m2319create((ContentKey) Scenes.Occluded, keyguardState)));
        this.transitionAnimation = flowBuilderM;
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        final int i2 = 0;
        this.lockscreenAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, DurationKt.toDuration(250, durationUnit), new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i2) {
                    case 0:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    case 1:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    default:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                }
            }
        }, null, null, 252);
        final int i3 = 1;
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, DurationKt.toDuration(250, durationUnit), new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i3) {
                    case 0:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    case 1:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    default:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                }
            }
        }, new LockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda2(), new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(0), 204);
        FlowKt.transformLatest(((ConfigurationInteractorImpl) configurationInteractor).dimensionPixelSize(R.dimen.lockscreen_to_occluded_transition_lockscreen_translation_y), new LockscreenToOccludedTransitionViewModel$special$$inlined$flatMapLatest$1(null, this));
        final int i4 = 2;
        this.deviceEntryParentViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, DurationKt.toDuration(250, durationUnit), new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToOccludedTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i4) {
                    case 0:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    case 1:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    default:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                }
            }
        }, new LockscreenToAodTransitionViewModel$$ExternalSyntheticLambda4(0), null, 236);
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public final Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }
}
