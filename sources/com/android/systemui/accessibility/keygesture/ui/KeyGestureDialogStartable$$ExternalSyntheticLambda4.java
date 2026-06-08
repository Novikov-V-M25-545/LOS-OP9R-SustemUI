package com.android.systemui.accessibility.keygesture.ui;

import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo;
import com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyGestureDialogStartable$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ KeyGestureDialogStartable.BaseDialogDelegate f$0;
    public /* synthetic */ KeyGestureConfirmInfo f$1;
    public /* synthetic */ SystemUIDialog f$2;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14) {
        /*
            r12 = this;
            com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$BaseDialogDelegate r0 = r12.f$0
            com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo r1 = r12.f$1
            com.android.systemui.statusbar.phone.SystemUIDialog r12 = r12.f$2
            r9 = r13
            androidx.compose.runtime.Composer r9 = (androidx.compose.runtime.Composer) r9
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r13 = r14.intValue()
            r14 = r13 & 3
            r2 = 2
            r3 = 0
            r4 = 1
            if (r14 == r2) goto L18
            r14 = r4
            goto L19
        L18:
            r14 = r3
        L19:
            r13 = r13 & r4
            boolean r13 = r9.shouldExecute(r14, r13)
            if (r13 == 0) goto L84
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L2b
            java.lang.String r13 = "com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.createDialog.<anonymous>.<anonymous>.<anonymous> (KeyGestureDialogStartable.kt:247)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r13)
        L2b:
            boolean r13 = r9.changedInstance(r0)
            boolean r14 = r9.changedInstance(r1)
            r13 = r13 | r14
            boolean r14 = r9.changedInstance(r12)
            r13 = r13 | r14
            java.lang.Object r14 = r9.rememberedValue()
            if (r13 != 0) goto L47
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r14 != r13) goto L58
        L47:
            com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$$ExternalSyntheticLambda8 r14 = new com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$$ExternalSyntheticLambda8
            r14.<init>()
            r14.f$0 = r0
            r14.f$1 = r1
            r14.f$2 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r14)
        L58:
            r2 = r14
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$$ExternalSyntheticLambda9 r12 = new com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$$ExternalSyntheticLambda9
            r12.<init>(r3)
            r12.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r13 = 54
            r14 = -1209314384(0xffffffffb7eb53b0, float:-2.8053153E-5)
            androidx.compose.runtime.internal.ComposableLambda r8 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r14, r4, r12, r9, r13)
            r10 = 1572864(0x180000, float:2.204052E-39)
            r11 = 62
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            com.android.compose.PlatformButtonsKt.PlatformButton(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L87
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L87
        L84:
            r9.skipToGroupEnd()
        L87:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$$ExternalSyntheticLambda4.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
