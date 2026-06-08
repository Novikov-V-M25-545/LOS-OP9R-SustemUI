package com.android.systemui.biometrics.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricAuthIconViewModel$special$$inlined$flatMapLatest$4 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$special$$inlined$flatMapLatest$4(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricAuthIconViewModel$special$$inlined$flatMapLatest$4 biometricAuthIconViewModel$special$$inlined$flatMapLatest$4 = new BiometricAuthIconViewModel$special$$inlined$flatMapLatest$4(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$4.L$0 = (FlowCollector) obj;
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$4.L$1 = obj2;
        return biometricAuthIconViewModel$special$$inlined$flatMapLatest$4.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r5.L$1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r5.label
            r4 = 1
            if (r3 == 0) goto L1b
            if (r3 != r4) goto L13
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1b:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$BiometricAuthModalities r1 = (com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.BiometricAuthModalities) r1
            int r6 = r1.ordinal()
            if (r6 == 0) goto L39
            if (r6 == r4) goto L39
            r1 = 2
            if (r6 == r1) goto L34
            r1 = 3
            if (r6 == r1) goto L39
            r1 = 4
            if (r6 == r1) goto L39
            kotlinx.coroutines.flow.EmptyFlow r6 = kotlinx.coroutines.flow.EmptyFlow.INSTANCE
            goto L3f
        L34:
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r6 = r5.this$0
            kotlinx.coroutines.flow.Flow r6 = r6.isAuthenticating
            goto L3f
        L39:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 r6 = kotlinx.coroutines.flow.FlowKt.flowOf(r6)
        L3f:
            r1 = 0
            r5.L$0 = r1
            r5.L$1 = r1
            r5.label = r4
            java.lang.Object r5 = kotlinx.coroutines.flow.FlowKt.emitAll(r0, r6, r5)
            if (r5 != r2) goto L4d
            return r2
        L4d:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$flatMapLatest$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
