package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsAppSelectorViewModel;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecordDetailsAppSelectorKt$$ExternalSyntheticLambda1 implements Function4 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ RecordDetailsAppSelectorViewModel f$2;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009b  */
    @Override // kotlin.jvm.functions.Function4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
        /*
            r8 = this;
            java.util.List r0 = r8.f$0
            kotlin.jvm.functions.Function1 r1 = r8.f$1
            com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsAppSelectorViewModel r8 = r8.f$2
            androidx.compose.foundation.pager.PagerScopeImpl r9 = (androidx.compose.foundation.pager.PagerScopeImpl) r9
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = r10.intValue()
            r5 = r11
            androidx.compose.runtime.Composer r5 = (androidx.compose.runtime.Composer) r5
            java.lang.Integer r12 = (java.lang.Integer) r12
            r12.getClass()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L21
            java.lang.String r10 = "com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsAppSelector.<anonymous>.<anonymous> (RecordDetailsAppSelector.kt:103)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r10)
        L21:
            r10 = 0
            if (r0 == 0) goto L2b
            java.lang.Object r11 = kotlin.collections.CollectionsKt.getOrNull(r9, r0)
            com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask r11 = (com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask) r11
            goto L2c
        L2b:
            r11 = r10
        L2c:
            if (r11 != 0) goto L39
            r8 = 1747610320(0x682a6ad0, float:3.2190906E24)
            r5.startReplaceGroup(r8)
            r5.endReplaceGroup()
            r8 = r10
            goto L83
        L39:
            r12 = 1747610321(0x682a6ad1, float:3.219091E24)
            r5.startReplaceGroup(r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "RecordDetailsAppSelector#taskViewModel_"
            r12.<init>(r0)
            r12.append(r9)
            java.lang.String r2 = r12.toString()
            boolean r9 = r5.changedInstance(r8)
            boolean r12 = r5.changedInstance(r11)
            r9 = r9 | r12
            java.lang.Object r12 = r5.rememberedValue()
            if (r9 != 0) goto L64
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r12 != r9) goto L74
        L64:
            com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsAppSelectorKt$$ExternalSyntheticLambda3 r12 = new com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsAppSelectorKt$$ExternalSyntheticLambda3
            r9 = 0
            r12.<init>(r9)
            r12.f$0 = r8
            r12.f$1 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r12)
        L74:
            r4 = r12
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r6 = 0
            r7 = 6
            r3 = 0
            java.lang.Object r8 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r2, r3, r4, r5, r6, r7)
            com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel r8 = (com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel) r8
            r5.endReplaceGroup()
        L83:
            boolean r9 = r5.changedInstance(r11)
            boolean r12 = r5.changed(r1)
            r9 = r9 | r12
            java.lang.Object r12 = r5.rememberedValue()
            r0 = 1
            if (r9 != 0) goto L9b
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r12 != r9) goto Laa
        L9b:
            com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsAppSelectorKt$$ExternalSyntheticLambda3 r12 = new com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsAppSelectorKt$$ExternalSyntheticLambda3
            r12.<init>(r0)
            r12.f$1 = r11
            r12.f$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r12)
        Laa:
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            r11 = 0
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r9, r11, r0, r10)
            r10 = 384(0x180, float:5.38E-43)
            com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsAppSelectorKt.AppPreview(r8, r12, r9, r5, r10)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Lc1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc1:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsAppSelectorKt$$ExternalSyntheticLambda1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
