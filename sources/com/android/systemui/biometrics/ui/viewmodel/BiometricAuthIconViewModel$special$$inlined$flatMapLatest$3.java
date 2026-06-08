package com.android.systemui.biometrics.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricAuthIconViewModel$special$$inlined$flatMapLatest$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$special$$inlined$flatMapLatest$3(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricAuthIconViewModel$special$$inlined$flatMapLatest$3 biometricAuthIconViewModel$special$$inlined$flatMapLatest$3 = new BiometricAuthIconViewModel$special$$inlined$flatMapLatest$3(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$3.L$0 = (FlowCollector) obj;
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$3.L$1 = obj2;
        return biometricAuthIconViewModel$special$$inlined$flatMapLatest$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009e A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r8.L$1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r8.label
            r4 = 1
            if (r3 == 0) goto L1c
            if (r3 != r4) goto L14
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9f
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1c:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$BiometricAuthModalities r1 = (com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.BiometricAuthModalities) r1
            int r9 = r1.ordinal()
            r1 = 0
            if (r9 == 0) goto L8c
            if (r9 == r4) goto L70
            r3 = 2
            if (r9 == r3) goto L54
            r3 = 3
            if (r9 == r3) goto L8c
            r3 = 4
            if (r9 == r3) goto L36
            kotlinx.coroutines.flow.EmptyFlow r9 = kotlinx.coroutines.flow.EmptyFlow.INSTANCE
            goto L92
        L36:
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r9 = r8.this$0
            kotlinx.coroutines.flow.Flow r3 = r9.isAuthenticated
            kotlinx.coroutines.flow.Flow r5 = r9.isAuthenticating
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$map$1 r6 = r9.isPendingConfirmation
            kotlinx.coroutines.flow.Flow r9 = r9.showingError
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$11 r7 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$11.INSTANCE
            kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 r9 = kotlinx.coroutines.flow.FlowKt.combine(r3, r5, r6, r9, r7)
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r3 = r8.this$0
            kotlinx.coroutines.flow.StateFlowImpl r5 = r3.previousIconWasError
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$12 r6 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$12
            r6.<init>(r3, r1)
            kotlinx.coroutines.flow.SafeFlow r9 = com.android.systemui.util.kotlin.FlowKt.sample(r9, r5, r6)
            goto L92
        L54:
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r9 = r8.this$0
            kotlinx.coroutines.flow.Flow r3 = r9.isAuthenticated
            kotlinx.coroutines.flow.Flow r5 = r9.isAuthenticating
            kotlinx.coroutines.flow.Flow r9 = r9.showingError
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$7 r6 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$7.INSTANCE
            kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 r9 = kotlinx.coroutines.flow.FlowKt.combine(r3, r5, r9, r6)
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r3 = r8.this$0
            kotlinx.coroutines.flow.StateFlowImpl r5 = r3.previousIconWasError
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$8 r6 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$8
            r6.<init>(r3, r1)
            kotlinx.coroutines.flow.SafeFlow r9 = com.android.systemui.util.kotlin.FlowKt.sample(r9, r5, r6)
            goto L92
        L70:
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r9 = r8.this$0
            kotlinx.coroutines.flow.Flow r3 = r9.isAuthenticated
            kotlinx.coroutines.flow.Flow r5 = r9.isAuthenticating
            kotlinx.coroutines.flow.Flow r9 = r9.showingError
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$3 r6 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$3.INSTANCE
            kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 r9 = kotlinx.coroutines.flow.FlowKt.combine(r3, r5, r9, r6)
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r3 = r8.this$0
            kotlinx.coroutines.flow.StateFlowImpl r5 = r3.previousIconWasError
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$4 r6 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$shouldAnimateIconView$1$4
            r6.<init>(r3, r1)
            kotlinx.coroutines.flow.SafeFlow r9 = com.android.systemui.util.kotlin.FlowKt.sample(r9, r5, r6)
            goto L92
        L8c:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 r9 = kotlinx.coroutines.flow.FlowKt.flowOf(r9)
        L92:
            r8.L$0 = r1
            r8.L$1 = r1
            r8.label = r4
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.emitAll(r0, r9, r8)
            if (r8 != r2) goto L9f
            return r2
        L9f:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$flatMapLatest$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
