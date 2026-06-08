package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleBarnKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ ExpandableNotificationRow f$1;

    public /* synthetic */ BundleBarnKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
        /*
            r9 = this;
            int r0 = r9.$r8$classId
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r2 = 1
            switch(r0) {
                case 0: goto L1b;
                default: goto L8;
            }
        L8:
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r0 = r9.f$1
            kotlin.jvm.functions.Function0 r9 = r9.f$0
            androidx.compose.runtime.Composer r10 = (androidx.compose.runtime.Composer) r10
            java.lang.Integer r11 = (java.lang.Integer) r11
            r11.getClass()
            int r11 = androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags(r2)
            com.android.systemui.statusbar.notification.collection.render.BundleBarnKt.HeaderComposeViewContent(r0, r9, r10, r11)
            return r1
        L1b:
            kotlin.jvm.functions.Function0 r4 = r9.f$0
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r9 = r9.f$1
            r5 = r10
            androidx.compose.runtime.Composer r5 = (androidx.compose.runtime.Composer) r5
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            r11 = r10 & 3
            r0 = 2
            r8 = 0
            if (r11 == r0) goto L30
            r11 = r2
            goto L31
        L30:
            r11 = r8
        L31:
            r10 = r10 & r2
            boolean r10 = r5.shouldExecute(r11, r10)
            if (r10 == 0) goto L87
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L43
            java.lang.String r10 = "com.android.systemui.statusbar.notification.collection.render.HeaderComposeViewContent.<anonymous> (BundleBarn.kt:177)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r10)
        L43:
            r6 = 6
            r7 = 6
            java.lang.String r2 = "BundleHeaderViewModel"
            r3 = 0
            java.lang.Object r10 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r2, r3, r4, r5, r6, r7)
            com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel r10 = (com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel) r10
            r11 = 0
            com.android.systemui.notifications.ui.composable.row.BundleHeaderKt.BundleHeader(r10, r11, r5, r8)
            boolean r11 = r5.changedInstance(r9)
            boolean r0 = r5.changedInstance(r10)
            r11 = r11 | r0
            java.lang.Object r0 = r5.rememberedValue()
            if (r11 != 0) goto L69
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r0 != r11) goto L78
        L69:
            com.android.systemui.statusbar.notification.collection.render.BundleBarnKt$$ExternalSyntheticLambda2 r0 = new com.android.systemui.statusbar.notification.collection.render.BundleBarnKt$$ExternalSyntheticLambda2
            r0.<init>()
            r0.f$0 = r9
            r0.f$1 = r10
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r0)
        L78:
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r10, r0, r5)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L8a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L8a
        L87:
            r5.skipToGroupEnd()
        L8a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.render.BundleBarnKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
