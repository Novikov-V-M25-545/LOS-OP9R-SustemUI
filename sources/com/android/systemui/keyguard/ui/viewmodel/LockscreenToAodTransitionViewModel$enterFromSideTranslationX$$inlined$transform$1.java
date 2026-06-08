package com.android.systemui.keyguard.ui.viewmodel;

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
public final class LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Flow $this_transform;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LockscreenToAodTransitionViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ FlowCollector $$this$flow;
        public /* synthetic */ LockscreenToAodTransitionViewModel this$0;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C02441 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public C02441(Continuation continuation) {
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
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1.AnonymousClass1.C02441
                if (r0 == 0) goto L13
                r0 = r6
                com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1$1$1 r0 = (com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1.AnonymousClass1.C02441) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1$1$1 r0 = new com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1$1$1
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L3f
                if (r2 != r3) goto L37
                java.lang.Object r4 = r0.L$4
                com.android.systemui.power.shared.model.WakefulnessModel r4 = (com.android.systemui.power.shared.model.WakefulnessModel) r4
                java.lang.Object r4 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                java.lang.Object r4 = r0.L$2
                com.android.systemui.keyguard.ui.StateToValue r4 = (com.android.systemui.keyguard.ui.StateToValue) r4
                java.lang.Object r4 = r0.L$1
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L6f
            L37:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L3f:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlinx.coroutines.flow.FlowCollector r6 = r4.$$this$flow
                com.android.systemui.keyguard.ui.StateToValue r5 = (com.android.systemui.keyguard.ui.StateToValue) r5
                com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel r4 = r4.this$0
                com.android.systemui.power.domain.interactor.PowerInteractor r4 = r4.powerInteractor
                kotlinx.coroutines.flow.StateFlow r4 = r4.detailedWakefulness
                java.lang.Object r4 = r4.getValue()
                com.android.systemui.power.shared.model.WakefulnessModel r4 = (com.android.systemui.power.shared.model.WakefulnessModel) r4
                com.android.systemui.power.shared.model.WakeSleepReason r4 = r4.lastSleepReason
                com.android.systemui.power.shared.model.WakeSleepReason r2 = com.android.systemui.power.shared.model.WakeSleepReason.FOLD
                if (r4 != r2) goto L6f
                r4 = 0
                r0.L$0 = r4
                r0.L$1 = r4
                r0.L$2 = r4
                r0.L$3 = r4
                r0.L$4 = r4
                r4 = 0
                r0.I$0 = r4
                r0.label = r3
                java.lang.Object r4 = r6.emit(r5, r0)
                if (r4 != r1) goto L6f
                return r1
            L6f:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.viewmodel.LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1(Flow flow, Continuation continuation, LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel) {
        super(2, continuation);
        this.$this_transform = flow;
        this.this$0 = lockscreenToAodTransitionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1 lockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1 = new LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1(this.$this_transform, continuation, this.this$0);
        lockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1.L$0 = obj;
        return lockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LockscreenToAodTransitionViewModel$enterFromSideTranslationX$$inlined$transform$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = this.$this_transform;
            LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = lockscreenToAodTransitionViewModel;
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
