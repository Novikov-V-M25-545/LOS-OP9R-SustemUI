package com.android.systemui.keyguard.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Object $keyguardEnabledInteractor$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ KeyguardEnabledInteractor $keyguardEnabledInteractor$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            Object L$6;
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

        /* JADX WARN: Code restructure failed: missing block: B:21:0x009a, code lost:
        
            if (r1.emit(r10, r9) == r0) goto L22;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
            /*
                r8 = this;
                boolean r9 = r10 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r9 == 0) goto L13
                r9 = r10
                com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1$2$1 r9 = (com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                int r0 = r9.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r0 & r1
                if (r2 == 0) goto L13
                int r0 = r0 - r1
                r9.label = r0
                goto L18
            L13:
                com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1$2$1 r9 = new com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1$2$1
                r9.<init>(r10)
            L18:
                java.lang.Object r10 = r9.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L51
                if (r1 == r3) goto L3b
                if (r1 != r2) goto L33
                java.lang.Object r8 = r9.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r9.L$1
                com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1$2$1 r8 = (com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto L9d
            L33:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3b:
                int r8 = r9.I$0
                java.lang.Object r1 = r9.L$5
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                java.lang.Object r1 = r9.L$4
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                java.lang.Object r3 = r9.L$3
                kotlinx.coroutines.flow.FlowCollector r3 = (kotlinx.coroutines.flow.FlowCollector) r3
                java.lang.Object r3 = r9.L$1
                com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1$2$1 r3 = (com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r3
                kotlin.ResultKt.throwOnFailure(r10)
                goto L84
            L51:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r1 = r8.$this_unsafeFlow
                com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor r8 = r8.$keyguardEnabledInteractor$inlined
                r9.L$0 = r4
                r9.L$1 = r4
                r9.L$2 = r4
                r9.L$3 = r4
                r9.L$4 = r1
                r9.L$5 = r4
                r9.L$6 = r4
                r10 = 0
                r9.I$0 = r10
                r9.I$1 = r10
                r9.label = r3
                com.android.systemui.user.domain.interactor.SelectedUserInteractor r3 = r8.selectedUserInteractor
                int r3 = r3.getSelectedUserId()
                kotlinx.coroutines.CoroutineDispatcher r5 = r8.backgroundDispatcher
                com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$isKeyguardSuppressed$2 r6 = new com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor$isKeyguardSuppressed$2
                r6.<init>(r8, r3, r4)
                java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r5, r6, r9)
                if (r8 != r0) goto L81
                goto L9c
            L81:
                r7 = r10
                r10 = r8
                r8 = r7
            L84:
                r9.L$0 = r4
                r9.L$1 = r4
                r9.L$2 = r4
                r9.L$3 = r4
                r9.L$4 = r4
                r9.L$5 = r4
                r9.L$6 = r4
                r9.I$0 = r8
                r9.label = r2
                java.lang.Object r8 = r1.emit(r10, r9)
                if (r8 != r0) goto L9d
            L9c:
                return r0
            L9d:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ KeyguardWakeDirectlyToGoneInteractor$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                ChannelLimitedFlowMerge channelLimitedFlowMerge = (ChannelLimitedFlowMerge) this.$this_unsafeTransform$inlined;
                KeyguardEnabledInteractor keyguardEnabledInteractor = (KeyguardEnabledInteractor) this.$keyguardEnabledInteractor$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.$keyguardEnabledInteractor$inlined = keyguardEnabledInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = channelLimitedFlowMerge.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                Flow[] flowArr = (Flow[]) this.$this_unsafeTransform$inlined;
                KeyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$2 keyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$2 = new KeyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$2();
                keyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$2.$flows = flowArr;
                VarHandle.storeStoreFence();
                Object objCombineInternal = CombineKt.combineInternal(continuation, keyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$2, new KeyguardWakeDirectlyToGoneInteractor$special$$inlined$combine$1$3((KeyguardInteractor) this.$keyguardEnabledInteractor$inlined, null), flowCollector, flowArr);
                return objCombineInternal == CoroutineSingletons.COROUTINE_SUSPENDED ? objCombineInternal : unit;
        }
    }
}
