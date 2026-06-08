package com.android.systemui.screencapture.record.largescreen.ui.compose;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LargeScreenCaptureContent implements ScreenCaptureContent {
    public DaggerReferenceGlobalRootComponent.ScreenCaptureRecordUiComponentImpl.SwitchingProvider.AnonymousClass2 viewModelFactory;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    @Override // com.android.systemui.screencapture.common.ui.compose.ScreenCaptureContent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Content(androidx.compose.runtime.Composer r10, int r11) {
        /*
            r9 = this;
            r0 = 1530527634(0x5b39ff92, float:5.2353873E16)
            androidx.compose.runtime.Composer r4 = r10.startRestartGroup(r0)
            boolean r10 = r4.changed(r9)
            r0 = 2
            r1 = 4
            if (r10 == 0) goto L11
            r10 = r1
            goto L12
        L11:
            r10 = r0
        L12:
            r10 = r10 | r11
            r11 = r10 & 3
            r7 = 0
            r8 = 1
            if (r11 == r0) goto L1b
            r11 = r8
            goto L1c
        L1b:
            r11 = r7
        L1c:
            r0 = r10 & 1
            boolean r11 = r4.shouldExecute(r11, r0)
            if (r11 == 0) goto La4
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L2f
            java.lang.String r11 = "com.android.systemui.screencapture.record.largescreen.ui.compose.LargeScreenCaptureContent.Content (LargeScreenCaptureContent.kt:32)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r11)
        L2f:
            androidx.compose.runtime.StaticProvidableCompositionLocal r11 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalContext
            java.lang.Object r11 = r4.consume(r11)
            android.content.Context r11 = (android.content.Context) r11
            int r11 = r11.getDisplayId()
            r10 = r10 & 14
            if (r10 == r1) goto L41
            r10 = r7
            goto L42
        L41:
            r10 = r8
        L42:
            boolean r0 = r4.changed(r11)
            r10 = r10 | r0
            java.lang.Object r0 = r4.rememberedValue()
            if (r10 != 0) goto L55
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r0 != r10) goto L64
        L55:
            com.android.systemui.screencapture.record.largescreen.ui.compose.LargeScreenCaptureContent$$ExternalSyntheticLambda0 r0 = new com.android.systemui.screencapture.record.largescreen.ui.compose.LargeScreenCaptureContent$$ExternalSyntheticLambda0
            r0.<init>()
            r0.f$0 = r9
            r0.f$1 = r11
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r0)
        L64:
            r3 = r0
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r5 = 6
            r6 = 6
            java.lang.String r1 = "PreCaptureViewModel"
            r2 = 0
            java.lang.Object r10 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r1, r2, r3, r4, r5, r6)
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel r10 = (com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel) r10
            com.android.systemui.lifecycle.Hydrator$StateDelegateProvider$provideDelegate$1 r11 = r10.isShowingUi$delegate
            kotlin.reflect.KProperty[] r0 = com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel.$$delegatedProperties
            r0 = r0[r8]
            androidx.compose.runtime.ParcelableSnapshotMutableState r11 = r11.$internalState
            java.lang.Object r11 = r11.getValue()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L93
            r11 = 576198837(0x225818b5, float:2.9286538E-18)
            r4.startReplaceGroup(r11)
            com.android.systemui.screencapture.record.largescreen.ui.compose.PreCaptureUIKt.PreCaptureUI(r10, r4, r7)
        L8f:
            r4.endReplaceGroup()
            goto L9a
        L93:
            r10 = 574660400(0x22409f30, float:2.6105125E-18)
            r4.startReplaceGroup(r10)
            goto L8f
        L9a:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto La7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto La7
        La4:
            r4.skipToGroupEnd()
        La7:
            androidx.compose.runtime.ScopeUpdateScope r10 = r4.endRestartGroup()
            if (r10 == 0) goto Lba
            com.android.systemui.screencapture.record.largescreen.ui.compose.LargeScreenCaptureContent$$ExternalSyntheticLambda1 r11 = new com.android.systemui.screencapture.record.largescreen.ui.compose.LargeScreenCaptureContent$$ExternalSyntheticLambda1
            r11.<init>()
            r11.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r11)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.compose.LargeScreenCaptureContent.Content(androidx.compose.runtime.Composer, int):void");
    }
}
