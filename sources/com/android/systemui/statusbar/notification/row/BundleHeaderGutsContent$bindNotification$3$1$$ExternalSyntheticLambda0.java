package com.android.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BundleHeaderGutsViewModel f$0;

    public /* synthetic */ BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r6, java.lang.Object r7) {
        /*
            r5 = this;
            int r0 = r5.$r8$classId
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r2 = 2
            r3 = 0
            r4 = 1
            com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel r5 = r5.f$0
            androidx.compose.runtime.Composer r6 = (androidx.compose.runtime.Composer) r6
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            switch(r0) {
                case 0: goto L65;
                default: goto L14;
            }
        L14:
            r0 = r7 & 3
            if (r0 == r2) goto L1a
            r0 = r4
            goto L1b
        L1a:
            r0 = r3
        L1b:
            r7 = r7 & r4
            boolean r7 = r6.shouldExecute(r0, r7)
            if (r7 == 0) goto L61
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L2d
            java.lang.String r7 = "com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent.bindNotification.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BundleHeaderGutsContent.kt:68)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r7)
        L2d:
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            boolean r0 = r6.changed(r5)
            java.lang.Object r2 = r6.rememberedValue()
            if (r0 != 0) goto L41
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto L4e
        L41:
            com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda2 r2 = new com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda2
            r2.<init>()
            r2.f$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.updateRememberedValue(r2)
        L4e:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r7, r4, r2)
            com.android.systemui.notifications.ui.composable.row.BundleHeaderGutsKt.BundleHeaderGuts(r5, r7, r6, r3)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L64
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L64
        L61:
            r6.skipToGroupEnd()
        L64:
            return r1
        L65:
            r0 = r7 & 3
            if (r0 == r2) goto L6b
            r0 = r4
            goto L6c
        L6b:
            r0 = r3
        L6c:
            r7 = r7 & r4
            boolean r7 = r6.shouldExecute(r0, r7)
            if (r7 == 0) goto La0
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L7e
            java.lang.String r7 = "com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent.bindNotification.<anonymous>.<anonymous>.<anonymous> (BundleHeaderGutsContent.kt:67)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r7)
        L7e:
            com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0 r7 = new com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0
            r7.<init>(r4)
            r7.f$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r5 = 54
            r0 = -2045466600(0xffffffff8614a818, float:-2.7959202E-35)
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r4, r7, r6, r5)
            r7 = 48
            com.android.compose.theme.PlatformThemeKt.PlatformTheme(r3, r5, r6, r7, r4)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto La3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto La3
        La0:
            r6.skipToGroupEnd()
        La3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
