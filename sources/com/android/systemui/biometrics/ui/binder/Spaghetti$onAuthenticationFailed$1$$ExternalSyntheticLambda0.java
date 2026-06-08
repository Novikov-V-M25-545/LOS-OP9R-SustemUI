package com.android.systemui.biometrics.ui.binder;

import com.android.systemui.biometrics.shared.model.BiometricModality;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Spaghetti f$0;
    public /* synthetic */ BiometricModality f$1;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
        /*
            r1 = this;
            com.android.systemui.biometrics.ui.binder.Spaghetti r0 = r1.f$0
            com.android.systemui.biometrics.shared.model.BiometricModality r1 = r1.f$1
            com.android.systemui.biometrics.ui.viewmodel.PromptMessage r2 = (com.android.systemui.biometrics.ui.viewmodel.PromptMessage) r2
            com.android.systemui.biometrics.ui.viewmodel.PromptHistoryImpl r3 = (com.android.systemui.biometrics.ui.viewmodel.PromptHistoryImpl) r3
            com.android.systemui.biometrics.shared.model.BiometricModalities r0 = r0.modalities
            boolean r0 = r0.getHasFaceAndFingerprint()
            if (r0 == 0) goto L25
            com.android.systemui.biometrics.shared.model.BiometricModality r0 = com.android.systemui.biometrics.shared.model.BiometricModality.Face
            if (r1 != r0) goto L25
            r2.getClass()
            boolean r1 = r2 instanceof com.android.systemui.biometrics.ui.viewmodel.PromptMessage.Error
            if (r1 != 0) goto L23
            java.util.Set r1 = r3.failures
            boolean r1 = r1.contains(r0)
            if (r1 == 0) goto L25
        L23:
            r1 = 1
            goto L26
        L25:
            r1 = 0
        L26:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.binder.Spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
