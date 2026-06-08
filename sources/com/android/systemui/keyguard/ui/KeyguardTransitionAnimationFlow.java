package com.android.systemui.keyguard.ui;

import android.view.animation.Interpolator;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardTransitionAnimationFlow {
    public final Lazy shadeInteractor;
    public final KeyguardTransitionInteractor transitionInteractor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FlowBuilder {
        public Edge edge;
        public /* synthetic */ KeyguardTransitionAnimationFlow this$0;
        public long transitionDuration;

        /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static final java.lang.Float access$sharedFlowWithState_74qcysc$stepToValue(float r2, float r3, kotlin.jvm.functions.Function0 r4, kotlin.jvm.functions.Function1 r5, android.view.animation.Interpolator r6, com.android.systemui.keyguard.shared.model.TransitionStep r7) {
            /*
                float r0 = r7.value
                float r0 = r0 - r2
                float r0 = r0 * r3
                com.android.systemui.keyguard.shared.model.TransitionState r2 = r7.transitionState
                int r2 = r2.ordinal()
                r3 = 0
                r7 = 1065353216(0x3f800000, float:1.0)
                r1 = 0
                if (r2 == 0) goto L27
                r4 = 1
                if (r2 == r4) goto L15
            L13:
                r2 = r1
                goto L38
            L15:
                int r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                if (r2 < 0) goto L1e
                java.lang.Float r2 = java.lang.Float.valueOf(r7)
                goto L38
            L1e:
                int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r2 < 0) goto L13
                java.lang.Float r2 = java.lang.Float.valueOf(r0)
                goto L38
            L27:
                if (r4 == 0) goto L2c
                r4.invoke()
            L2c:
                float r2 = java.lang.Math.min(r7, r0)
                float r2 = java.lang.Math.max(r3, r2)
                java.lang.Float r2 = java.lang.Float.valueOf(r2)
            L38:
                if (r2 == 0) goto L4d
                float r2 = r2.floatValue()
                float r2 = r6.getInterpolation(r2)
                java.lang.Float r2 = java.lang.Float.valueOf(r2)
                java.lang.Object r2 = r5.invoke(r2)
                java.lang.Float r2 = (java.lang.Float) r2
                return r2
            L4d:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow.FlowBuilder.access$sharedFlowWithState_74qcysc$stepToValue(float, float, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, android.view.animation.Interpolator, com.android.systemui.keyguard.shared.model.TransitionStep):java.lang.Float");
        }

        /* JADX INFO: renamed from: sharedFlow-74qcysc$default, reason: not valid java name */
        public static KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 m2321sharedFlow74qcysc$default(FlowBuilder flowBuilder, long j, Function1 function1, long j2, Function0 function0, Function0 function02, Function0 function03, Interpolator interpolator, String str, int i) {
            long duration;
            if ((i & 1) != 0) {
                j = flowBuilder.transitionDuration;
            }
            long j3 = j;
            if ((i & 4) != 0) {
                int i2 = Duration.$r8$clinit;
                duration = DurationKt.toDuration(0, DurationUnit.MILLISECONDS);
            } else {
                duration = j2;
            }
            Flow flowM2324sharedFlowWithState74qcysc = flowBuilder.m2324sharedFlowWithState74qcysc(j3, function1, duration, (i & 8) != 0 ? null : function0, (i & 16) != 0 ? null : function02, (i & 32) != 0 ? null : function03, (i & 64) != 0 ? Interpolators.LINEAR : interpolator);
            KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 = new KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1();
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = flowM2324sharedFlowWithState74qcysc;
            VarHandle.storeStoreFence();
            return keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
        }

        /* JADX INFO: renamed from: sharedFlowWithShade-74qcysc$default, reason: not valid java name */
        public static KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 m2322sharedFlowWithShade74qcysc$default(FlowBuilder flowBuilder, long j, Function2 function2, Function1 function1, Function1 function12, int i) {
            KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4 keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4;
            long j2 = (i & 1) != 0 ? flowBuilder.transitionDuration : j;
            int i2 = Duration.$r8$clinit;
            int i3 = 0;
            long duration = DurationKt.toDuration(0, DurationUnit.MILLISECONDS);
            KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4 keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda42 = null;
            Function1 function13 = (i & 16) != 0 ? null : function1;
            Function1 function14 = (i & 32) != 0 ? null : function12;
            Interpolator interpolator = Interpolators.LINEAR;
            flowBuilder.getClass();
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2 keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2 = new KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2();
            keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2.f$0 = function2;
            keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2.f$1 = ref$BooleanRef;
            VarHandle.storeStoreFence();
            KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow = flowBuilder.this$0;
            KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4 keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda43 = new KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4(2);
            keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda43.f$1 = ref$BooleanRef;
            keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda43.f$0 = keyguardTransitionAnimationFlow;
            VarHandle.storeStoreFence();
            if (function13 != null) {
                keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4 = new KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4(i3);
                keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4.f$0 = function13;
                keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4.f$1 = ref$BooleanRef;
                VarHandle.storeStoreFence();
            } else {
                keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4 = null;
            }
            if (function14 != null) {
                keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda42 = new KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4(1);
                keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda42.f$0 = function14;
                keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda42.f$1 = ref$BooleanRef;
                VarHandle.storeStoreFence();
            }
            Flow flowM2324sharedFlowWithState74qcysc = flowBuilder.m2324sharedFlowWithState74qcysc(j2, keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda2, duration, keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda43, keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda4, keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda42, interpolator);
            KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 = new KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1();
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = flowM2324sharedFlowWithState74qcysc;
            VarHandle.storeStoreFence();
            return keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
        }

        /* JADX INFO: renamed from: sharedFlowWithState-74qcysc$default, reason: not valid java name */
        public static /* synthetic */ Flow m2323sharedFlowWithState74qcysc$default(FlowBuilder flowBuilder, long j, Function1 function1, long j2, Function0 function0, Function0 function02, Function0 function03, Interpolator interpolator, String str, int i) {
            long duration;
            if ((i & 4) != 0) {
                int i2 = Duration.$r8$clinit;
                duration = DurationKt.toDuration(0, DurationUnit.MILLISECONDS);
            } else {
                duration = j2;
            }
            return flowBuilder.m2324sharedFlowWithState74qcysc(j, function1, duration, (i & 8) != 0 ? null : function0, (i & 16) != 0 ? null : function02, (i & 32) != 0 ? null : function03, (i & 64) != 0 ? Interpolators.LINEAR : interpolator);
        }

        public final KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 immediatelyTransitionTo(float f) {
            int i = Duration.$r8$clinit;
            long duration = DurationKt.toDuration(1, DurationUnit.MILLISECONDS);
            KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda0 keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda0 = new KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda0();
            keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda0.f$0 = f;
            VarHandle.storeStoreFence();
            KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1 keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1 = new KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1();
            keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1.f$0 = f;
            VarHandle.storeStoreFence();
            KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1 keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda12 = new KeyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1();
            keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda12.f$0 = f;
            VarHandle.storeStoreFence();
            return m2321sharedFlow74qcysc$default(this, duration, keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda0, 0L, null, keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda1, keyguardTransitionAnimationFlow$FlowBuilder$$ExternalSyntheticLambda12, null, null, 204);
        }

        public final FlowBuilder setupWithoutSceneContainer(Edge.StateToState stateToState) {
            return this.this$0.m2320setupVtjQ1oo(this.transitionDuration, stateToState);
        }

        /* JADX INFO: renamed from: sharedFlowWithState-74qcysc, reason: not valid java name */
        public final Flow m2324sharedFlowWithState74qcysc(long j, Function1 function1, long j2, Function0 function0, Function0 function02, Function0 function03, Interpolator interpolator) {
            long j3 = this.transitionDuration;
            int i = Duration.$r8$clinit;
            if (j <= 0) {
                throw new IllegalArgumentException("duration must be a positive number: ".concat(Duration.m2666toStringimpl(j)));
            }
            if (Duration.m2657compareToLRDsOJo(Duration.m2662plusLRDsOJo(j2, j), j3) > 0) {
                String strM2666toStringimpl = Duration.m2666toStringimpl(j2);
                String strM2666toStringimpl2 = Duration.m2666toStringimpl(j);
                throw new IllegalArgumentException(MediaType$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("startTime(", strM2666toStringimpl, ") + duration(", strM2666toStringimpl2, ") must be <= transitionDuration("), Duration.m2666toStringimpl(j3), ")"));
            }
            float fM2658divLRDsOJo = (float) Duration.m2658divLRDsOJo(j2, j3);
            float fM2658divLRDsOJo2 = (float) Duration.m2658divLRDsOJo(j3, j);
            Flow flowTransition = this.this$0.transitionInteractor.transition(this.edge);
            KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1 = new KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1();
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = flowTransition;
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$onCancel$inlined = function02;
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$onFinish$inlined = function03;
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$start$inlined = fM2658divLRDsOJo;
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$chunks$inlined = fM2658divLRDsOJo2;
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$onStart$inlined = function0;
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$onStep$inlined = function1;
            keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.$interpolator$inlined = interpolator;
            VarHandle.storeStoreFence();
            return FlowKt.distinctUntilChanged(keyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1);
        }
    }

    public KeyguardTransitionAnimationFlow(KeyguardTransitionInteractor keyguardTransitionInteractor, Lazy lazy) {
        this.transitionInteractor = keyguardTransitionInteractor;
        this.shadeInteractor = lazy;
    }

    /* JADX INFO: renamed from: setup-VtjQ1oo, reason: not valid java name */
    public final FlowBuilder m2320setupVtjQ1oo(long j, Edge edge) {
        FlowBuilder flowBuilder = new FlowBuilder();
        flowBuilder.this$0 = this;
        flowBuilder.transitionDuration = j;
        flowBuilder.edge = edge;
        VarHandle.storeStoreFence();
        return flowBuilder;
    }
}
