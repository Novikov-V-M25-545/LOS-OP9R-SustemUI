package com.android.systemui.keyguard.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SwipeToDismissInteractor$special$$inlined$filter$1 implements Flow {
    public /* synthetic */ SharedFlowImpl $this_unsafeTransform$inlined;
    public /* synthetic */ SwipeToDismissInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.SwipeToDismissInteractor$special$$inlined$filter$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ SwipeToDismissInteractor this$0;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.SwipeToDismissInteractor$special$$inlined$filter$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                com.android.systemui.keyguard.domain.interactor.SwipeToDismissInteractor r0 = r6.this$0
                com.android.systemui.keyguard.domain.interactor.KeyguardInteractor r1 = r0.keyguardInteractor
                boolean r2 = r8 instanceof com.android.systemui.keyguard.domain.interactor.SwipeToDismissInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                if (r2 == 0) goto L17
                r2 = r8
                com.android.systemui.keyguard.domain.interactor.SwipeToDismissInteractor$special$$inlined$filter$1$2$1 r2 = (com.android.systemui.keyguard.domain.interactor.SwipeToDismissInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.label = r3
                goto L1c
            L17:
                com.android.systemui.keyguard.domain.interactor.SwipeToDismissInteractor$special$$inlined$filter$1$2$1 r2 = new com.android.systemui.keyguard.domain.interactor.SwipeToDismissInteractor$special$$inlined$filter$1$2$1
                r2.<init>(r8)
            L1c:
                java.lang.Object r8 = r2.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r4 = r2.label
                r5 = 1
                if (r4 == 0) goto L3b
                if (r4 != r5) goto L33
                java.lang.Object r6 = r2.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r2.L$1
                com.android.systemui.keyguard.domain.interactor.SwipeToDismissInteractor$special$$inlined$filter$1$2$1 r6 = (com.android.systemui.keyguard.domain.interactor.SwipeToDismissInteractor$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto L88
            L33:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L3b:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
                r8 = r7
                com.android.systemui.shade.data.repository.FlingInfo r8 = (com.android.systemui.shade.data.repository.FlingInfo) r8
                if (r8 == 0) goto L88
                boolean r8 = r8.expand
                if (r8 != 0) goto L88
                kotlinx.coroutines.flow.ReadonlyStateFlow r8 = r1.statusBarState
                kotlinx.coroutines.flow.StateFlow r8 = r8.$$delegate_0
                java.lang.Object r8 = r8.getValue()
                com.android.systemui.keyguard.shared.model.StatusBarState r4 = com.android.systemui.keyguard.shared.model.StatusBarState.SHADE_LOCKED
                if (r8 == r4) goto L88
                com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor r8 = r0.transitionInteractor
                kotlinx.coroutines.flow.StateFlow r8 = r8.startedKeyguardTransitionStep
                java.lang.Object r8 = r8.getValue()
                com.android.systemui.keyguard.shared.model.TransitionStep r8 = (com.android.systemui.keyguard.shared.model.TransitionStep) r8
                com.android.systemui.keyguard.shared.model.KeyguardState r8 = r8.to
                com.android.systemui.keyguard.shared.model.KeyguardState r0 = com.android.systemui.keyguard.shared.model.KeyguardState.LOCKSCREEN
                if (r8 != r0) goto L88
                kotlinx.coroutines.flow.StateFlowImpl r8 = r1.isKeyguardDismissible
                java.lang.Object r8 = r8.getValue()
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 == 0) goto L88
                r8 = 0
                r2.L$0 = r8
                r2.L$1 = r8
                r2.L$2 = r8
                r2.L$3 = r8
                r8 = 0
                r2.I$0 = r8
                r2.label = r5
                java.lang.Object r6 = r6.emit(r7, r2)
                if (r6 != r3) goto L88
                return r3
            L88:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.SwipeToDismissInteractor$special$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        SharedFlowImpl sharedFlowImpl = this.$this_unsafeTransform$inlined;
        SwipeToDismissInteractor swipeToDismissInteractor = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = swipeToDismissInteractor;
        VarHandle.storeStoreFence();
        sharedFlowImpl.collect(anonymousClass2, continuation);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }
}
