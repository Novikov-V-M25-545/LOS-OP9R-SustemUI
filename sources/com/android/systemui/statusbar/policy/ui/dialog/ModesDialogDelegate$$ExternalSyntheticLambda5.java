package com.android.systemui.statusbar.policy.ui.dialog;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ModesDialogDelegate$$ExternalSyntheticLambda5 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ModesDialogDelegate$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r17, java.lang.Object r18) {
        /*
            r16 = this;
            r0 = r16
            int r1 = r0.$r8$classId
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r3 = 0
            r4 = 2
            r5 = 1
            java.lang.Object r0 = r0.f$0
            switch(r1) {
                case 0: goto L71;
                default: goto Le;
            }
        Le:
            com.android.systemui.statusbar.phone.SystemUIDialog r0 = (com.android.systemui.statusbar.phone.SystemUIDialog) r0
            r13 = r17
            androidx.compose.runtime.Composer r13 = (androidx.compose.runtime.Composer) r13
            r1 = r18
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r6 = r1 & 3
            if (r6 == r4) goto L21
            r3 = r5
        L21:
            r1 = r1 & r5
            boolean r1 = r13.shouldExecute(r3, r1)
            if (r1 == 0) goto L6d
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L33
            java.lang.String r1 = "com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.ModesDialogContent.<anonymous>.<anonymous> (ModesDialogDelegate.kt:142)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1)
        L33:
            boolean r1 = r13.changedInstance(r0)
            java.lang.Object r3 = r13.rememberedValue()
            if (r1 != 0) goto L45
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r3 != r1) goto L52
        L45:
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda0 r3 = new com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda0
            r3.<init>(r5)
            r3.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r3)
        L52:
            r6 = r3
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            androidx.compose.runtime.internal.ComposableLambda r12 = com.android.systemui.statusbar.policy.ui.dialog.ComposableSingletons$ModesDialogDelegateKt.f62lambda$1945132068
            r14 = 1572864(0x180000, float:2.204052E-39)
            r15 = 62
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            com.android.compose.PlatformButtonsKt.PlatformButton(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L70
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L70
        L6d:
            r13.skipToGroupEnd()
        L70:
            return r2
        L71:
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate r0 = (com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate) r0
            r9 = r17
            androidx.compose.runtime.Composer r9 = (androidx.compose.runtime.Composer) r9
            r1 = r18
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r6 = r1 & 3
            if (r6 == r4) goto L84
            r3 = r5
        L84:
            r1 = r1 & r5
            boolean r1 = r9.shouldExecute(r3, r1)
            if (r1 == 0) goto Lb0
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L96
            java.lang.String r1 = "com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.ModesDialogContent.<anonymous>.<anonymous> (ModesDialogDelegate.kt:135)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1)
        L96:
            javax.inject.Provider r0 = r0.viewModel
            java.lang.Object r0 = r0.get()
            r6 = r0
            com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModesDialogViewModel r6 = (com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModesDialogViewModel) r6
            r10 = 0
            r11 = 6
            r7 = 0
            r8 = 0
            com.android.systemui.statusbar.policy.ui.dialog.composable.ModeTileGridKt.ModeTileGrid(r6, r7, r8, r9, r10, r11)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lb3
        Lb0:
            r9.skipToGroupEnd()
        Lb3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda5.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
