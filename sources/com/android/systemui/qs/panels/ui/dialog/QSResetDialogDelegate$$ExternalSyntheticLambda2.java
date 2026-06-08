package com.android.systemui.qs.panels.ui.dialog;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSResetDialogDelegate$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ SystemUIDialog f$0;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
        /*
            r7 = this;
            com.android.systemui.statusbar.phone.SystemUIDialog r7 = r7.f$0
            r5 = r8
            androidx.compose.runtime.Composer r5 = (androidx.compose.runtime.Composer) r5
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r8 = r9.intValue()
            r9 = r8 & 3
            r0 = 2
            r1 = 1
            if (r9 == r0) goto L13
            r9 = r1
            goto L14
        L13:
            r9 = 0
        L14:
            r8 = r8 & r1
            boolean r8 = r5.shouldExecute(r9, r8)
            if (r8 == 0) goto L5c
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L26
            java.lang.String r8 = "com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate.ResetConfirmationDialog.<anonymous> (QSResetDialogDelegate.kt:93)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r8)
        L26:
            boolean r8 = r5.changedInstance(r7)
            java.lang.Object r9 = r5.rememberedValue()
            if (r8 != 0) goto L38
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r9 != r8) goto L45
        L38:
            com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate$$ExternalSyntheticLambda5 r9 = new com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate$$ExternalSyntheticLambda5
            r9.<init>()
            r9.f$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r9)
        L45:
            r0 = r9
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.internal.ComposableLambda r4 = com.android.systemui.qs.panels.ui.dialog.ComposableSingletons$QSResetDialogDelegateKt.f51lambda$1910124833
            r6 = 24576(0x6000, float:3.4438E-41)
            r1 = 0
            r2 = 0
            r3 = 0
            com.android.compose.PlatformButtonsKt.PlatformTextButton(r0, r1, r2, r3, r4, r5, r6)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L5f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L5f
        L5c:
            r5.skipToGroupEnd()
        L5f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.dialog.QSResetDialogDelegate$$ExternalSyntheticLambda2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
