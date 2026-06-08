package com.android.systemui.bouncer.data.repository;

import android.telephony.euicc.EuiccManager;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SimBouncerRepositoryImpl$special$$inlined$map$3 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ReadonlyStateFlow $this_unsafeTransform$inlined;
    public /* synthetic */ Object this$0;

    /* JADX INFO: renamed from: com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ SimBouncerRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            int I$2;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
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

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0098, code lost:
        
            if (r9.emit(r10, r0) == r1) goto L22;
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
                boolean r0 = r10 instanceof com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3$2$1 r0 = (com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3$2$1 r0 = new com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L51
                if (r2 == r4) goto L3b
                if (r2 != r3) goto L33
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3$2$1 r8 = (com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto L9b
            L33:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L3b:
                int r8 = r0.I$0
                java.lang.Object r9 = r0.L$5
                kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
                java.lang.Object r9 = r0.L$4
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r2 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                java.lang.Object r2 = r0.L$1
                com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3$2$1 r2 = (com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r2
                kotlin.ResultKt.throwOnFailure(r10)
                goto L84
            L51:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
                java.lang.Number r9 = (java.lang.Number) r9
                int r9 = r9.intValue()
                com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl r8 = r8.this$0
                kotlinx.coroutines.CoroutineDispatcher r2 = r8.backgroundDispatcher
                com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$activeSubscriptionInfo$1$1 r6 = new com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$activeSubscriptionInfo$1$1
                r6.<init>(r8, r9, r5)
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.L$4 = r10
                r0.L$5 = r5
                r8 = 0
                r0.I$0 = r8
                r0.I$1 = r9
                r0.I$2 = r8
                r0.label = r4
                java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r2, r6, r0)
                if (r9 != r1) goto L81
                goto L9a
            L81:
                r7 = r10
                r10 = r9
                r9 = r7
            L84:
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.L$4 = r5
                r0.L$5 = r5
                r0.I$0 = r8
                r0.label = r3
                java.lang.Object r8 = r9.emit(r10, r0)
                if (r8 != r1) goto L9b
            L9a:
                return r1
            L9b:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.data.repository.SimBouncerRepositoryImpl$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ SimBouncerRepositoryImpl$special$$inlined$map$3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                ReadonlyStateFlow readonlyStateFlow = this.$this_unsafeTransform$inlined;
                SimBouncerRepositoryImpl simBouncerRepositoryImpl = (SimBouncerRepositoryImpl) this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = simBouncerRepositoryImpl;
                VarHandle.storeStoreFence();
                Object objCollect = readonlyStateFlow.$$delegate_0.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                ReadonlyStateFlow readonlyStateFlow2 = this.$this_unsafeTransform$inlined;
                EuiccManager euiccManager = (EuiccManager) this.this$0;
                SimBouncerRepositoryImpl$special$$inlined$map$4$2 simBouncerRepositoryImpl$special$$inlined$map$4$2 = new SimBouncerRepositoryImpl$special$$inlined$map$4$2();
                simBouncerRepositoryImpl$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                simBouncerRepositoryImpl$special$$inlined$map$4$2.$euiccManager$inlined = euiccManager;
                VarHandle.storeStoreFence();
                Object objCollect2 = readonlyStateFlow2.$$delegate_0.collect(simBouncerRepositoryImpl$special$$inlined$map$4$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
        }
    }
}
