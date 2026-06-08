package com.android.systemui.keyguard.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardInteractor$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    int I$0;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ KeyguardInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardInteractor$special$$inlined$flatMapLatest$2(KeyguardInteractor keyguardInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = keyguardInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardInteractor$special$$inlined$flatMapLatest$2 keyguardInteractor$special$$inlined$flatMapLatest$2 = new KeyguardInteractor$special$$inlined$flatMapLatest$2(this.this$0, (Continuation) obj3);
        keyguardInteractor$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        keyguardInteractor$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return keyguardInteractor$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0056, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(500, r9) == r2) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007a, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.emitAll(r0, r10, r9) != r2) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
    
        return r2;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r9.L$1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r9.label
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L2f
            if (r3 == r5) goto L1f
            if (r3 != r4) goto L17
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7d
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L1f:
            java.lang.Object r0 = r9.L$4
            com.android.systemui.keyguard.shared.model.DozeTransitionModel r0 = (com.android.systemui.keyguard.shared.model.DozeTransitionModel) r0
            java.lang.Object r0 = r9.L$3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            java.lang.Object r0 = r9.L$2
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L59
        L2f:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.keyguard.shared.model.DozeTransitionModel r1 = (com.android.systemui.keyguard.shared.model.DozeTransitionModel) r1
            com.android.systemui.keyguard.shared.model.DozeStateModel$Companion r10 = com.android.systemui.keyguard.shared.model.DozeStateModel.Companion
            com.android.systemui.keyguard.shared.model.DozeStateModel r1 = r1.to
            r10.getClass()
            boolean r10 = com.android.systemui.keyguard.shared.model.DozeStateModel.Companion.isDozeOff(r1)
            if (r10 == 0) goto L64
            r9.L$0 = r6
            r9.L$1 = r6
            r9.L$2 = r0
            r9.L$3 = r6
            r9.L$4 = r6
            r10 = 0
            r9.I$0 = r10
            r9.label = r5
            r7 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r7, r9)
            if (r10 != r2) goto L59
            goto L7c
        L59:
            com.android.systemui.keyguard.domain.interactor.KeyguardInteractor r10 = r9.this$0
            kotlinx.coroutines.flow.ReadonlyStateFlow r10 = r10.isDreaming
            r7 = 50
            kotlinx.coroutines.flow.Flow r10 = kotlinx.coroutines.flow.FlowKt.debounce(r10, r7)
            goto L6a
        L64:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 r10 = kotlinx.coroutines.flow.FlowKt.flowOf(r10)
        L6a:
            r9.L$0 = r6
            r9.L$1 = r6
            r9.L$2 = r6
            r9.L$3 = r6
            r9.L$4 = r6
            r9.label = r4
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.emitAll(r0, r10, r9)
            if (r9 != r2) goto L7d
        L7c:
            return r2
        L7d:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$flatMapLatest$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
