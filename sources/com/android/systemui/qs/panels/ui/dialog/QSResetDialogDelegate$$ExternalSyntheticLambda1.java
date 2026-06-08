package com.android.systemui.qs.panels.ui.dialog;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSResetDialogDelegate$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ SystemUIDialog f$0;
    public /* synthetic */ QSResetDialogDelegate f$1;

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r12, java.lang.Object r13) {
        /*
            r11 = this;
            com.android.systemui.statusbar.phone.SystemUIDialog r0 = r11.f$0
            com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate r11 = r11.f$1
            r8 = r12
            androidx.compose.runtime.Composer r8 = (androidx.compose.runtime.Composer) r8
            java.lang.Integer r13 = (java.lang.Integer) r13
            int r12 = r13.intValue()
            r13 = r12 & 3
            r1 = 2
            r2 = 1
            if (r13 == r1) goto L15
            r13 = r2
            goto L16
        L15:
            r13 = 0
        L16:
            r12 = r12 & r2
            boolean r12 = r8.shouldExecute(r13, r12)
            if (r12 == 0) goto L69
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L28
            java.lang.String r12 = "com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate.ResetConfirmationDialog.<anonymous> (QSResetDialogDelegate.kt:82)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r12)
        L28:
            boolean r12 = r8.changedInstance(r0)
            boolean r13 = r8.changedInstance(r11)
            r12 = r12 | r13
            java.lang.Object r13 = r8.rememberedValue()
            if (r12 != 0) goto L3f
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r13 != r12) goto L4e
        L3f:
            com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate$$ExternalSyntheticLambda4 r13 = new com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate$$ExternalSyntheticLambda4
            r13.<init>()
            r13.f$0 = r0
            r13.f$1 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r13)
        L4e:
            r1 = r13
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.internal.ComposableLambda r7 = com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt.f53lambda$2137619221
            r9 = 1572864(0x180000, float:2.204052E-39)
            r10 = 62
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            com.android.compose.PlatformButtonsKt.PlatformButton(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L6c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L6c
        L69:
            r8.skipToGroupEnd()
        L6c:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate$$ExternalSyntheticLambda1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
