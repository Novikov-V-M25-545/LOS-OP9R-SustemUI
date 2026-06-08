package com.android.systemui.biometrics.ui.viewmodel;

import com.android.systemui.util.kotlin.Quint;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class BiometricAuthIconViewModel$iconAsset$1$4 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ BiometricAuthIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthIconViewModel$iconAsset$1$4(BiometricAuthIconViewModel biometricAuthIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = biometricAuthIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        BiometricAuthIconViewModel$iconAsset$1$4 biometricAuthIconViewModel$iconAsset$1$4 = new BiometricAuthIconViewModel$iconAsset$1$4(this.this$0, (Continuation) obj3);
        biometricAuthIconViewModel$iconAsset$1$4.L$0 = (Quint) obj;
        biometricAuthIconViewModel$iconAsset$1$4.Z$0 = zBooleanValue;
        return biometricAuthIconViewModel$iconAsset$1$4.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            com.android.systemui.util.kotlin.Quint r0 = (com.android.systemui.util.kotlin.Quint) r0
            boolean r1 = r5.Z$0
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r5.label
            if (r2 != 0) goto L66
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.Object r6 = r0.first
            com.android.systemui.display.shared.model.DisplayRotation r6 = (com.android.systemui.display.shared.model.DisplayRotation) r6
            java.lang.Object r2 = r0.second
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.Object r3 = r0.third
            com.android.systemui.biometrics.ui.viewmodel.PromptAuthState r3 = (com.android.systemui.biometrics.ui.viewmodel.PromptAuthState) r3
            java.lang.Object r4 = r0.fourth
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.lang.Object r0 = r0.fifth
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel r5 = r5.this$0
            boolean r3 = r3.isAuthenticated
            r5.getClass()
            if (r3 == 0) goto L43
            if (r1 == 0) goto L3e
            r5 = 2131886090(0x7f12000a, float:1.940675E38)
            goto L60
        L3e:
            int r5 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.getSfpsAsset_fingerprintToSuccess(r6, r2)
            goto L60
        L43:
            r5 = 2131886092(0x7f12000c, float:1.9406753E38)
            r3 = 2131886109(0x7f12001d, float:1.9406788E38)
            if (r4 == 0) goto L56
            if (r1 == 0) goto L52
            int r5 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.getSfpsAsset_errorToFingerprint(r6, r2)
            goto L60
        L52:
            if (r2 == 0) goto L60
        L54:
            r5 = r3
            goto L60
        L56:
            if (r0 == 0) goto L5d
            int r5 = com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.getSfpsAsset_fingerprintToError(r6, r2)
            goto L60
        L5d:
            if (r2 == 0) goto L60
            goto L54
        L60:
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            return r6
        L66:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$iconAsset$1$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
