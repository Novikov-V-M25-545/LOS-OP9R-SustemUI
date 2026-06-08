package com.android.systemui.biometrics.ui.view;

import android.content.Context;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BiometricPromptFallbackViewKt$$ExternalSyntheticLambda5 implements Function4 {
    public /* synthetic */ PromptFallbackViewModel f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ Spaghetti.Callback f$2;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0085  */
    @Override // kotlin.jvm.functions.Function4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r15, java.lang.Object r16, java.lang.Object r17, java.lang.Object r18) {
        /*
            r14 = this;
            com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel r0 = r14.f$0
            android.content.Context r1 = r14.f$1
            com.android.systemui.biometrics.ui.binder.Spaghetti$Callback r14 = r14.f$2
            r2 = r15
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r5 = r2.intValue()
            r2 = r16
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r6 = r2.intValue()
            r11 = r17
            androidx.compose.runtime.Composer r11 = (androidx.compose.runtime.Composer) r11
            r2 = r18
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r3 = r2 & 6
            if (r3 != 0) goto L30
            boolean r3 = r11.changed(r5)
            if (r3 == 0) goto L2d
            r3 = 4
            goto L2e
        L2d:
            r3 = 2
        L2e:
            r3 = r3 | r2
            goto L31
        L30:
            r3 = r2
        L31:
            r2 = r2 & 48
            if (r2 != 0) goto L41
            boolean r2 = r11.changed(r6)
            if (r2 == 0) goto L3e
            r2 = 32
            goto L40
        L3e:
            r2 = 16
        L40:
            r3 = r3 | r2
        L41:
            r2 = r3 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r2 == r4) goto L49
            r2 = 1
            goto L4a
        L49:
            r2 = 0
        L4a:
            r4 = r3 & 1
            boolean r2 = r11.shouldExecute(r2, r4)
            if (r2 == 0) goto Laf
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L5d
            java.lang.String r2 = "com.android.systemui.biometrics.ui.view.BiometricPromptFallbackView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BiometricPromptFallbackView.kt:154)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2)
        L5d:
            r2 = r3
            androidx.compose.ui.graphics.vector.ImageVector r3 = androidx.compose.material.icons.outlined.SettingsKt.getSettings()
            r4 = 2131952122(0x7f1301fa, float:1.9540678E38)
            java.lang.String r4 = androidx.compose.ui.res.StringResources_androidKt.stringResource(r11, r4)
            boolean r7 = r11.changedInstance(r0)
            boolean r8 = r11.changedInstance(r1)
            r7 = r7 | r8
            boolean r8 = r11.changedInstance(r14)
            r7 = r7 | r8
            java.lang.Object r8 = r11.rememberedValue()
            if (r7 != 0) goto L85
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r8 != r7) goto L96
        L85:
            com.android.systemui.biometrics.ui.view.BiometricPromptFallbackViewKt$$ExternalSyntheticLambda12 r8 = new com.android.systemui.biometrics.ui.view.BiometricPromptFallbackViewKt$$ExternalSyntheticLambda12
            r8.<init>()
            r8.f$0 = r0
            r8.f$1 = r1
            r8.f$2 = r14
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r8)
        L96:
            r10 = r8
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            int r14 = r2 << 6
            r12 = r14 & 8064(0x1f80, float:1.13E-41)
            r13 = 112(0x70, float:1.57E-43)
            r7 = 0
            r8 = 0
            r9 = 0
            com.android.systemui.biometrics.ui.view.BiometricPromptFallbackViewKt.OptionItem(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto Lb2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lb2
        Laf:
            r11.skipToGroupEnd()
        Lb2:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.view.BiometricPromptFallbackViewKt$$ExternalSyntheticLambda5.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
