package com.android.systemui.keyguard.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4 implements Flow {
    public /* synthetic */ KeyguardEnabledInteractor $keyguardEnabledInteractor$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ KeyguardEnabledInteractor $keyguardEnabledInteractor$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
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

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0098, code lost:
        
            if (r8.emit(r2, r0) == r1) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4$2$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4$2$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L53
                if (r2 == r4) goto L3b
                if (r2 != r3) goto L33
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4$2$1 r7 = (com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto L9b
            L33:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3b:
                int r7 = r0.I$0
                java.lang.Object r8 = r0.L$5
                com.android.systemui.keyguard.domain.interactor.ShowWhileAwakeReason r8 = (com.android.systemui.keyguard.domain.interactor.ShowWhileAwakeReason) r8
                java.lang.Object r8 = r0.L$4
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r2 = r0.L$2
                java.lang.Object r4 = r0.L$1
                com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4$2$1 r4 = (com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r9)
                goto L7c
            L53:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                r2 = r8
                com.android.systemui.keyguard.domain.interactor.ShowWhileAwakeReason r2 = (com.android.systemui.keyguard.domain.interactor.ShowWhileAwakeReason) r2
                com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor r7 = r7.$keyguardEnabledInteractor$inlined
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r8
                r0.L$3 = r9
                r0.L$4 = r5
                r0.L$5 = r5
                r2 = 0
                r0.I$0 = r2
                r0.I$1 = r2
                r0.label = r4
                java.lang.Object r7 = r7.isKeyguardEnabledAndNotSuppressed(r0)
                if (r7 != r1) goto L77
                goto L9a
            L77:
                r6 = r9
                r9 = r7
                r7 = r2
                r2 = r8
                r8 = r6
            L7c:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto L9b
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.L$4 = r5
                r0.L$5 = r5
                r0.I$0 = r7
                r0.label = r3
                java.lang.Object r7 = r8.emit(r2, r0)
                if (r7 != r1) goto L9b
            L9a:
                return r1
            L9b:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ KeyguardShowWhileAwakeInteractor$special$$inlined$filter$4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        switch (this.$r8$classId) {
            case 0:
                KeyguardShowWhileAwakeInteractor$special$$inlined$map$1 keyguardShowWhileAwakeInteractor$special$$inlined$map$1 = (KeyguardShowWhileAwakeInteractor$special$$inlined$map$1) this.$this_unsafeTransform$inlined;
                KeyguardEnabledInteractor keyguardEnabledInteractor = this.$keyguardEnabledInteractor$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.$keyguardEnabledInteractor$inlined = keyguardEnabledInteractor;
                VarHandle.storeStoreFence();
                Object objCollect = keyguardShowWhileAwakeInteractor$special$$inlined$map$1.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
            default:
                SharedFlowImpl sharedFlowImpl = (SharedFlowImpl) this.$this_unsafeTransform$inlined;
                KeyguardEnabledInteractor keyguardEnabledInteractor2 = this.$keyguardEnabledInteractor$inlined;
                KeyguardShowWhileAwakeInteractor$special$$inlined$filter$5$2 keyguardShowWhileAwakeInteractor$special$$inlined$filter$5$2 = new KeyguardShowWhileAwakeInteractor$special$$inlined$filter$5$2();
                keyguardShowWhileAwakeInteractor$special$$inlined$filter$5$2.$this_unsafeFlow = flowCollector;
                keyguardShowWhileAwakeInteractor$special$$inlined$filter$5$2.$keyguardEnabledInteractor$inlined = keyguardEnabledInteractor2;
                VarHandle.storeStoreFence();
                sharedFlowImpl.collect(keyguardShowWhileAwakeInteractor$special$$inlined$filter$5$2, continuation);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }
}
