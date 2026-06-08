package com.android.systemui.biometrics.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricAuthIconViewModel$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$special$$inlined$flatMapLatest$2(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricAuthIconViewModel$special$$inlined$flatMapLatest$2 biometricAuthIconViewModel$special$$inlined$flatMapLatest$2 = new BiometricAuthIconViewModel$special$$inlined$flatMapLatest$2(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        biometricAuthIconViewModel$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return biometricAuthIconViewModel$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r11.L$1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r11.label
            r4 = 1
            if (r3 == 0) goto L1b
            if (r3 != r4) goto L13
            kotlin.ResultKt.throwOnFailure(r12)
            goto L69
        L13:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1b:
            kotlin.ResultKt.throwOnFailure(r12)
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$BiometricAuthModalities r1 = (com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.BiometricAuthModalities) r1
            int r12 = r1.ordinal()
            r1 = 0
            if (r12 == 0) goto L47
            if (r12 == r4) goto L47
            r3 = 2
            if (r12 == r3) goto L35
            r3 = 3
            if (r12 == r3) goto L47
            r3 = 4
            if (r12 == r3) goto L47
            kotlinx.coroutines.flow.EmptyFlow r12 = kotlinx.coroutines.flow.EmptyFlow.INSTANCE
            goto L5c
        L35:
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r12 = r11.this$0
            kotlinx.coroutines.flow.Flow r3 = r12.isAuthenticated
            kotlinx.coroutines.flow.Flow r5 = r12.isAuthenticating
            kotlinx.coroutines.flow.Flow r6 = r12.showingError
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$contentDescriptionId$1$2 r7 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$contentDescriptionId$1$2
            r7.<init>(r12, r1)
            kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 r12 = kotlinx.coroutines.flow.FlowKt.combine(r3, r5, r6, r7)
            goto L5c
        L47:
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r12 = r11.this$0
            kotlinx.coroutines.flow.Flow r5 = r12.hasSfps
            kotlinx.coroutines.flow.Flow r6 = r12.isAuthenticated
            kotlinx.coroutines.flow.Flow r7 = r12.isAuthenticating
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$map$1 r8 = r12.isPendingConfirmation
            kotlinx.coroutines.flow.Flow r9 = r12.showingError
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$contentDescriptionId$1$1 r10 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$contentDescriptionId$1$1
            r10.<init>(r12, r1)
            kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 r12 = kotlinx.coroutines.flow.FlowKt.combine(r5, r6, r7, r8, r9, r10)
        L5c:
            r11.L$0 = r1
            r11.L$1 = r1
            r11.label = r4
            java.lang.Object r11 = kotlinx.coroutines.flow.FlowKt.emitAll(r0, r12, r11)
            if (r11 != r2) goto L69
            return r2
        L69:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$special$$inlined$flatMapLatest$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
