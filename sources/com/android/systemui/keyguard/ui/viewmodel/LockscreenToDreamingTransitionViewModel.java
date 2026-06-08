package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.ContentKey;
import com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.phone.ScrimState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockscreenToDreamingTransitionViewModel implements DeviceEntryIconTransition {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long DREAMING_ANIMATION_DURATION_MS;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 deviceEntryParentViewAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 lockscreenAlpha;
    public final LockscreenToDreamingTransitionViewModel$special$$inlined$map$1 scrimAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 shortcutsAlpha;
    public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 statusBarAlpha;

    static {
        int i = FromLockscreenTransitionInteractor.$r8$clinit;
        DREAMING_ANIMATION_DURATION_MS = Duration.m2659getInWholeMillisecondsimpl(FromLockscreenTransitionInteractor.TO_DREAMING_DURATION);
    }

    public LockscreenToDreamingTransitionViewModel(KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow) {
        long j = FromLockscreenTransitionInteractor.TO_DREAMING_DURATION;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilderM = AlternateBouncerToGoneTransitionViewModel$$ExternalSyntheticOutline0.m(keyguardState, KeyguardState.DREAMING, keyguardTransitionAnimationFlow.m2320setupVtjQ1oo(j, Edge.Companion.m2319create((ContentKey) Scenes.Dream, keyguardState)));
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        final int i2 = 0;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2322sharedFlowWithShade74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, DurationKt.toDuration(250, durationUnit), new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i2) {
                    case 0:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    case 1:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    case 2:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    default:
                        return Float.valueOf((1 - f.floatValue()) * (((Boolean) obj2).booleanValue() ? ScrimState.SHADE_LOCKED.getBehindAlpha() : ScrimState.KEYGUARD.getBehindAlpha()));
                }
            }
        }, null, null, 252);
        this.lockscreenAlpha = keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2322sharedFlowWithShade74qcysc$default;
        final int i3 = 1;
        this.shortcutsAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, DurationKt.toDuration(250, durationUnit), new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i3) {
                    case 0:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    case 1:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    case 2:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    default:
                        return Float.valueOf((1 - f.floatValue()) * (((Boolean) obj2).booleanValue() ? ScrimState.SHADE_LOCKED.getBehindAlpha() : ScrimState.KEYGUARD.getBehindAlpha()));
                }
            }
        }, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                float behindAlpha;
                Boolean bool = (Boolean) obj;
                switch (i2) {
                    case 0:
                        bool.getClass();
                        int i4 = LockscreenToDreamingTransitionViewModel.$r8$clinit;
                        behindAlpha = 1.0f;
                        break;
                    case 1:
                        bool.getClass();
                        int i5 = LockscreenToDreamingTransitionViewModel.$r8$clinit;
                        behindAlpha = 0.0f;
                        break;
                    default:
                        bool.booleanValue();
                        behindAlpha = ScrimState.KEYGUARD.getBehindAlpha();
                        break;
                }
                return Float.valueOf(behindAlpha);
            }
        }, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                float behindAlpha;
                Boolean bool = (Boolean) obj;
                switch (i3) {
                    case 0:
                        bool.getClass();
                        int i4 = LockscreenToDreamingTransitionViewModel.$r8$clinit;
                        behindAlpha = 1.0f;
                        break;
                    case 1:
                        bool.getClass();
                        int i5 = LockscreenToDreamingTransitionViewModel.$r8$clinit;
                        behindAlpha = 0.0f;
                        break;
                    default:
                        bool.booleanValue();
                        behindAlpha = ScrimState.KEYGUARD.getBehindAlpha();
                        break;
                }
                return Float.valueOf(behindAlpha);
            }
        }, 204);
        final int i4 = 2;
        this.deviceEntryParentViewAlpha = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, DurationKt.toDuration(250, durationUnit), new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i4) {
                    case 0:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    case 1:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    case 2:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    default:
                        return Float.valueOf((1 - f.floatValue()) * (((Boolean) obj2).booleanValue() ? ScrimState.SHADE_LOCKED.getBehindAlpha() : ScrimState.KEYGUARD.getBehindAlpha()));
                }
            }
        }, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                float behindAlpha;
                Boolean bool = (Boolean) obj;
                switch (i3) {
                    case 0:
                        bool.getClass();
                        int i42 = LockscreenToDreamingTransitionViewModel.$r8$clinit;
                        behindAlpha = 1.0f;
                        break;
                    case 1:
                        bool.getClass();
                        int i5 = LockscreenToDreamingTransitionViewModel.$r8$clinit;
                        behindAlpha = 0.0f;
                        break;
                    default:
                        bool.booleanValue();
                        behindAlpha = ScrimState.KEYGUARD.getBehindAlpha();
                        break;
                }
                return Float.valueOf(behindAlpha);
            }
        }, null, 236);
        long duration = DurationKt.toDuration(250, durationUnit);
        final int i5 = 3;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2322sharedFlowWithShade74qcysc$default2 = KeyguardTransitionAnimationFlow.FlowBuilder.m2322sharedFlowWithShade74qcysc$default(flowBuilderM, duration, new Function2() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Float f = (Float) obj;
                switch (i5) {
                    case 0:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    case 1:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    case 2:
                        return ((Boolean) obj2).booleanValue() ? Float.valueOf(0.0f) : Float.valueOf(1.0f - f.floatValue());
                    default:
                        return Float.valueOf((1 - f.floatValue()) * (((Boolean) obj2).booleanValue() ? ScrimState.SHADE_LOCKED.getBehindAlpha() : ScrimState.KEYGUARD.getBehindAlpha()));
                }
            }
        }, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                float behindAlpha;
                Boolean bool = (Boolean) obj;
                switch (i4) {
                    case 0:
                        bool.getClass();
                        int i42 = LockscreenToDreamingTransitionViewModel.$r8$clinit;
                        behindAlpha = 1.0f;
                        break;
                    case 1:
                        bool.getClass();
                        int i52 = LockscreenToDreamingTransitionViewModel.$r8$clinit;
                        behindAlpha = 0.0f;
                        break;
                    default:
                        bool.booleanValue();
                        behindAlpha = ScrimState.KEYGUARD.getBehindAlpha();
                        break;
                }
                return Float.valueOf(behindAlpha);
            }
        }, new Function1() { // from class: com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                float behindAlpha;
                Boolean bool = (Boolean) obj;
                switch (i3) {
                    case 0:
                        bool.getClass();
                        int i42 = LockscreenToDreamingTransitionViewModel.$r8$clinit;
                        behindAlpha = 1.0f;
                        break;
                    case 1:
                        bool.getClass();
                        int i52 = LockscreenToDreamingTransitionViewModel.$r8$clinit;
                        behindAlpha = 0.0f;
                        break;
                    default:
                        bool.booleanValue();
                        behindAlpha = ScrimState.KEYGUARD.getBehindAlpha();
                        break;
                }
                return Float.valueOf(behindAlpha);
            }
        }, 204);
        LockscreenToDreamingTransitionViewModel$special$$inlined$map$1 lockscreenToDreamingTransitionViewModel$special$$inlined$map$1 = new LockscreenToDreamingTransitionViewModel$special$$inlined$map$1();
        lockscreenToDreamingTransitionViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2322sharedFlowWithShade74qcysc$default2;
        VarHandle.storeStoreFence();
        this.scrimAlpha = lockscreenToDreamingTransitionViewModel$special$$inlined$map$1;
        this.statusBarAlpha = keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2322sharedFlowWithShade74qcysc$default;
    }

    @Override // com.android.systemui.keyguard.ui.transitions.DeviceEntryIconTransition
    public final Flow getDeviceEntryParentViewAlpha() {
        return this.deviceEntryParentViewAlpha;
    }
}
