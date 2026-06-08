package com.android.systemui.keyguard.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2 implements FlowCollector {
    public /* synthetic */ String $overrideAffordanceId$inlined;
    public /* synthetic */ KeyguardQuickAffordancePosition $position$inlined;
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ KeyguardQuickAffordanceInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2$1, reason: invalid class name */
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
            return KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2.this.emit(null, this);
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
            boolean r0 = r8 instanceof com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2$1 r0 = (com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2$1 r0 = new com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
            java.lang.Object r6 = r0.L$1
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2$1 r6 = (com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2.AnonymousClass1) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L93
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.FlowCollector r8 = r6.$this_unsafeFlow
            java.util.Map r7 = (java.util.Map) r7
            java.lang.String r2 = r6.$overrideAffordanceId$inlined
            r4 = 0
            if (r2 == 0) goto L6b
            java.lang.String r5 = "none"
            boolean r5 = r2.equals(r5)
            if (r5 == 0) goto L4f
            kotlin.collections.EmptyList r2 = kotlin.collections.EmptyList.INSTANCE
            goto L6c
        L4f:
            com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor r5 = r6.this$0
            dagger.Lazy r5 = r5.repository
            java.lang.Object r5 = r5.get()
            com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository r5 = (com.android.systemui.keyguard.data.repository.KeyguardQuickAffordanceRepository) r5
            java.util.Map r5 = r5.configsByAffordanceId
            java.lang.Object r2 = r5.get(r2)
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig r2 = (com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig) r2
            if (r2 == 0) goto L68
            java.util.List r2 = java.util.Collections.singletonList(r2)
            goto L6c
        L68:
            kotlin.collections.EmptyList r2 = kotlin.collections.EmptyList.INSTANCE
            goto L6c
        L6b:
            r2 = r4
        L6c:
            if (r2 != 0) goto L7f
            com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition r6 = r6.$position$inlined
            java.lang.String r6 = r6.toSlotId()
            java.lang.Object r6 = r7.get(r6)
            r2 = r6
            java.util.List r2 = (java.util.List) r2
            if (r2 != 0) goto L7f
            kotlin.collections.EmptyList r2 = kotlin.collections.EmptyList.INSTANCE
        L7f:
            r0.L$0 = r4
            r0.L$1 = r4
            r0.L$2 = r4
            r0.L$3 = r4
            r6 = 0
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r6 = r8.emit(r2, r0)
            if (r6 != r1) goto L93
            return r1
        L93:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardQuickAffordanceInteractor$quickAffordanceInternal$$inlined$map$1$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
