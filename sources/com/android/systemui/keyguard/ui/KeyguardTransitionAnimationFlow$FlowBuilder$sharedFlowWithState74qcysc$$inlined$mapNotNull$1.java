package com.android.systemui.keyguard.ui;

import android.view.animation.Interpolator;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState-74qcysc$$inlined$mapNotNull$1, reason: invalid class name */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1 implements Flow {
    public /* synthetic */ float $chunks$inlined;
    public /* synthetic */ Interpolator $interpolator$inlined;
    public /* synthetic */ Function0 $onCancel$inlined;
    public /* synthetic */ Function0 $onFinish$inlined;
    public /* synthetic */ Function0 $onStart$inlined;
    public /* synthetic */ Function1 $onStep$inlined;
    public /* synthetic */ float $start$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState-74qcysc$$inlined$mapNotNull$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ float $chunks$inlined;
        public /* synthetic */ Interpolator $interpolator$inlined;
        public /* synthetic */ Function0 $onCancel$inlined;
        public /* synthetic */ Function0 $onFinish$inlined;
        public /* synthetic */ Function0 $onStart$inlined;
        public /* synthetic */ Function1 $onStep$inlined;
        public /* synthetic */ float $start$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState-74qcysc$$inlined$mapNotNull$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
            /*
                r13 = this;
                kotlin.jvm.functions.Function1 r3 = r13.$onStep$inlined
                boolean r0 = r15 instanceof com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L16
                r0 = r15
                com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState-74qcysc$$inlined$mapNotNull$1$2$1 r0 = (com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r1 & r2
                if (r4 == 0) goto L16
                int r1 = r1 - r2
                r0.label = r1
            L14:
                r15 = r0
                goto L1c
            L16:
                com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState-74qcysc$$inlined$mapNotNull$1$2$1 r0 = new com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState-74qcysc$$inlined$mapNotNull$1$2$1
                r0.<init>(r15)
                goto L14
            L1c:
                java.lang.Object r0 = r15.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r15.label
                r7 = 1
                if (r1 == 0) goto L40
                if (r1 != r7) goto L38
                java.lang.Object r13 = r15.L$4
                com.android.systemui.keyguard.ui.StateToValue r13 = (com.android.systemui.keyguard.ui.StateToValue) r13
                java.lang.Object r13 = r15.L$3
                kotlinx.coroutines.flow.FlowCollector r13 = (kotlinx.coroutines.flow.FlowCollector) r13
                java.lang.Object r13 = r15.L$1
                com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState-74qcysc$$inlined$mapNotNull$1$2$1 r13 = (com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.AnonymousClass2.AnonymousClass1) r13
                kotlin.ResultKt.throwOnFailure(r0)
                goto Laf
            L38:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L40:
                kotlin.ResultKt.throwOnFailure(r0)
                kotlinx.coroutines.flow.FlowCollector r8 = r13.$this_unsafeFlow
                r5 = r14
                com.android.systemui.keyguard.shared.model.TransitionStep r5 = (com.android.systemui.keyguard.shared.model.TransitionStep) r5
                com.android.systemui.keyguard.ui.StateToValue r14 = new com.android.systemui.keyguard.ui.StateToValue
                com.android.systemui.keyguard.shared.model.KeyguardState r9 = r5.from
                com.android.systemui.keyguard.shared.model.KeyguardState r10 = r5.to
                com.android.systemui.keyguard.shared.model.TransitionState r11 = r5.transitionState
                int r0 = r11.ordinal()
                r12 = 0
                if (r0 == 0) goto L8a
                if (r0 == r7) goto L7d
                r1 = 2
                if (r0 == r1) goto L72
                r1 = 3
                if (r0 != r1) goto L6c
                kotlin.jvm.functions.Function0 r13 = r13.$onCancel$inlined
                if (r13 == 0) goto L6a
                java.lang.Object r13 = r13.invoke()
                java.lang.Float r13 = (java.lang.Float) r13
                goto L96
            L6a:
                r13 = r12
                goto L96
            L6c:
                kotlin.NoWhenBranchMatchedException r13 = new kotlin.NoWhenBranchMatchedException
                r13.<init>()
                throw r13
            L72:
                kotlin.jvm.functions.Function0 r13 = r13.$onFinish$inlined
                if (r13 == 0) goto L6a
                java.lang.Object r13 = r13.invoke()
                java.lang.Float r13 = (java.lang.Float) r13
                goto L96
            L7d:
                float r0 = r13.$start$inlined
                float r1 = r13.$chunks$inlined
                kotlin.jvm.functions.Function0 r2 = r13.$onStart$inlined
                android.view.animation.Interpolator r4 = r13.$interpolator$inlined
                java.lang.Float r13 = com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow.FlowBuilder.access$sharedFlowWithState_74qcysc$stepToValue(r0, r1, r2, r3, r4, r5)
                goto L96
            L8a:
                float r0 = r13.$start$inlined
                float r1 = r13.$chunks$inlined
                kotlin.jvm.functions.Function0 r2 = r13.$onStart$inlined
                android.view.animation.Interpolator r4 = r13.$interpolator$inlined
                java.lang.Float r13 = com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow.FlowBuilder.access$sharedFlowWithState_74qcysc$stepToValue(r0, r1, r2, r3, r4, r5)
            L96:
                r14.<init>(r9, r10, r11, r13)
                r15.L$0 = r12
                r15.L$1 = r12
                r15.L$2 = r12
                r15.L$3 = r12
                r15.L$4 = r12
                r13 = 0
                r15.I$0 = r13
                r15.label = r7
                java.lang.Object r13 = r8.emit(r14, r15)
                if (r13 != r6) goto Laf
                return r6
            Laf:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlowWithState74qcysc$$inlined$mapNotNull$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        Function0 function0 = this.$onCancel$inlined;
        Function0 function02 = this.$onFinish$inlined;
        float f = this.$start$inlined;
        float f2 = this.$chunks$inlined;
        Function0 function03 = this.$onStart$inlined;
        Function1 function1 = this.$onStep$inlined;
        Interpolator interpolator = this.$interpolator$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.$onCancel$inlined = function0;
        anonymousClass2.$onFinish$inlined = function02;
        anonymousClass2.$start$inlined = f;
        anonymousClass2.$chunks$inlined = f2;
        anonymousClass2.$onStart$inlined = function03;
        anonymousClass2.$onStep$inlined = function1;
        anonymousClass2.$interpolator$inlined = interpolator;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
