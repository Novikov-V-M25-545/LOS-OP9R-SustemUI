package com.android.systemui.flashlight.ui.dialog;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FlashlightDialogDelegate$$ExternalSyntheticLambda5 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ FlashlightDialogDelegate$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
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
                case 0: goto L79;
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
            if (r1 == 0) goto L75
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L33
            java.lang.String r1 = "com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate.FlashlightDialogContent.<anonymous>.<anonymous> (FlashlightDialogDelegate.kt:125)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1)
        L33:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            java.lang.String r3 = "flashlight_done"
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.platform.TestTagKt.testTag(r1, r3)
            boolean r1 = r13.changedInstance(r0)
            java.lang.Object r3 = r13.rememberedValue()
            if (r1 != 0) goto L4d
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r3 != r1) goto L5a
        L4d:
            com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$$ExternalSyntheticLambda1 r3 = new com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$$ExternalSyntheticLambda1
            r3.<init>(r5)
            r3.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r3)
        L5a:
            r6 = r3
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            androidx.compose.runtime.internal.ComposableLambda r12 = com.android.systemui.flashlight.ui.dialog.ComposableSingletons$FlashlightDialogDelegateKt.lambda$913879069
            r14 = 1572912(0x180030, float:2.204119E-39)
            r15 = 60
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            com.android.compose.PlatformButtonsKt.PlatformButton(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L78
        L75:
            r13.skipToGroupEnd()
        L78:
            return r2
        L79:
            com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel r0 = (com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel) r0
            r1 = r17
            androidx.compose.runtime.Composer r1 = (androidx.compose.runtime.Composer) r1
            r6 = r18
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            r7 = r6 & 3
            if (r7 == r4) goto L8d
            r4 = r5
            goto L8e
        L8d:
            r4 = r3
        L8e:
            r5 = r5 & r6
            boolean r4 = r1.shouldExecute(r4, r5)
            if (r4 == 0) goto Lae
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto La0
            java.lang.String r4 = "com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate.FlashlightDialogContent.<anonymous>.<anonymous> (FlashlightDialogDelegate.kt:123)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r4)
        La0:
            r4 = 0
            com.android.systemui.flashlight.ui.composable.FlashlightSliderKt.FlashlightSliderContainer(r0, r4, r1, r3)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lb1
        Lae:
            r1.skipToGroupEnd()
        Lb1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$$ExternalSyntheticLambda5.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
