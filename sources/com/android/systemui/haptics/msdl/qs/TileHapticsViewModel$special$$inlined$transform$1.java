package com.android.systemui.haptics.msdl.qs;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TileHapticsViewModel$special$$inlined$transform$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Flow $this_transform;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TileHapticsViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ FlowCollector $$this$flow;
        public /* synthetic */ TileHapticsViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01311 extends ContinuationImpl {
            int I$0;
            int I$1;
            int I$2;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public C01311(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1.AnonymousClass1.C01311
                if (r0 == 0) goto L13
                r0 = r8
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1$1$1 r0 = (com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1.AnonymousClass1.C01311) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1$1$1 r0 = new com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1$1$1
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L3b
                if (r2 != r3) goto L33
                java.lang.Object r6 = r0.L$3
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileHapticsState r6 = (com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.TileHapticsState) r6
                java.lang.Object r6 = r0.L$2
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r0.L$1
                kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L95
            L33:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L3b:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r8 = r6.$$this$flow
                com.android.systemui.util.kotlin.WithPrev r7 = (com.android.systemui.util.kotlin.WithPrev) r7
                java.lang.Object r2 = r7.previousValue
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r7 = r7.newValue
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel r6 = r6.this$0
                kotlinx.coroutines.flow.StateFlowImpl r4 = r6.tileAnimationState
                java.lang.Object r4 = r4.getValue()
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileAnimationState r5 = com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.TileAnimationState.IDLE
                if (r4 != r5) goto L7a
                kotlinx.coroutines.flow.StateFlowImpl r6 = r6.tileInteractionState
                java.lang.Object r6 = r6.getValue()
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileInteractionState r4 = com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.TileInteractionState.CLICKED
                if (r6 != r4) goto L7a
                r6 = 2
                if (r2 != r3) goto L70
                if (r7 != r6) goto L70
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileHapticsState r6 = com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.TileHapticsState.TOGGLE_ON
                goto L7c
            L70:
                if (r2 != r6) goto L77
                if (r7 != r3) goto L77
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileHapticsState r6 = com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.TileHapticsState.TOGGLE_OFF
                goto L7c
            L77:
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileHapticsState r6 = com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.TileHapticsState.NO_HAPTICS
                goto L7c
            L7a:
                com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileHapticsState r6 = com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.TileHapticsState.NO_HAPTICS
            L7c:
                r4 = 0
                r0.L$0 = r4
                r0.L$1 = r4
                r0.L$2 = r4
                r0.L$3 = r4
                r4 = 0
                r0.I$0 = r4
                r0.I$1 = r2
                r0.I$2 = r7
                r0.label = r3
                java.lang.Object r6 = r8.emit(r6, r0)
                if (r6 != r1) goto L95
                return r1
            L95:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$special$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileHapticsViewModel$special$$inlined$transform$1(Flow flow, Continuation continuation, TileHapticsViewModel tileHapticsViewModel) {
        super(2, continuation);
        this.$this_transform = flow;
        this.this$0 = tileHapticsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TileHapticsViewModel$special$$inlined$transform$1 tileHapticsViewModel$special$$inlined$transform$1 = new TileHapticsViewModel$special$$inlined$transform$1(this.$this_transform, continuation, this.this$0);
        tileHapticsViewModel$special$$inlined$transform$1.L$0 = obj;
        return tileHapticsViewModel$special$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TileHapticsViewModel$special$$inlined$transform$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = this.$this_transform;
            TileHapticsViewModel tileHapticsViewModel = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = tileHapticsViewModel;
            anonymousClass1.$$this$flow = flowCollector;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
