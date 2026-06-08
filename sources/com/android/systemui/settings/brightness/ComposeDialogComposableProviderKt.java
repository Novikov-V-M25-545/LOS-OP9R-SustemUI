package com.android.systemui.settings.brightness;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ComposeDialogComposableProviderKt {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void BrightnessSliderForDialog(com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel.Factory r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            r0 = -1594089644(0xffffffffa0fc1f54, float:-4.2711192E-19)
            androidx.compose.runtime.Composer r4 = r9.startRestartGroup(r0)
            boolean r9 = r4.changed(r8)
            r0 = 2
            r1 = 4
            if (r9 == 0) goto L11
            r9 = r1
            goto L12
        L11:
            r9 = r0
        L12:
            r9 = r9 | r10
            r10 = r9 & 3
            r2 = 0
            r7 = 1
            if (r10 == r0) goto L1b
            r10 = r7
            goto L1c
        L1b:
            r10 = r2
        L1c:
            r0 = r9 & 1
            boolean r10 = r4.shouldExecute(r10, r0)
            if (r10 == 0) goto La0
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L2f
            java.lang.String r10 = "com.android.systemui.settings.brightness.BrightnessSliderForDialog (ComposeDialogComposableProvider.kt:44)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r10)
        L2f:
            r9 = r9 & 14
            if (r9 == r1) goto L34
            goto L35
        L34:
            r2 = r7
        L35:
            java.lang.Object r9 = r4.rememberedValue()
            if (r2 != 0) goto L43
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r9 != r10) goto L50
        L43:
            com.android.systemui.settings.brightness.ComposeDialogComposableProviderKt$$ExternalSyntheticLambda0 r9 = new com.android.systemui.settings.brightness.ComposeDialogComposableProviderKt$$ExternalSyntheticLambda0
            r9.<init>()
            r9.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r9)
        L50:
            r3 = r9
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r5 = 6
            r6 = 6
            java.lang.String r1 = "BrightnessDialog.viewModel"
            r2 = 0
            java.lang.Object r9 = com.android.systemui.lifecycle.SysUiViewModelKt.rememberViewModel(r1, r2, r3, r4, r5, r6)
            com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel r9 = (com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel) r9
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L69
            java.lang.String r10 = "com.android.systemui.brightness.ui.compose.ContainerColors.Companion.<get-defaultContainerColor> (BrightnessSlider.kt:571)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r10)
        L69:
            r10 = 2131101176(0x7f0605f8, float:1.7814754E38)
            long r0 = androidx.compose.ui.res.ColorResources_androidKt.colorResource(r4, r10)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L79
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L79:
            com.android.systemui.brightness.ui.compose.ContainerColors r10 = new com.android.systemui.brightness.ui.compose.ContainerColors
            r10.<init>(r0, r0)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            r1 = 0
            r2 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r0, r1, r7, r2)
            r1 = 8
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m739constructorimpl(r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m124padding3ABfNKs(r0, r1)
            r1 = 48
            com.android.systemui.brightness.ui.compose.BrightnessSliderKt.BrightnessSliderContainer(r9, r0, r10, r4, r1)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto La3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto La3
        La0:
            r4.skipToGroupEnd()
        La3:
            androidx.compose.runtime.ScopeUpdateScope r9 = r4.endRestartGroup()
            if (r9 == 0) goto Lb6
            com.android.systemui.settings.brightness.ComposeDialogComposableProviderKt$$ExternalSyntheticLambda1 r10 = new com.android.systemui.settings.brightness.ComposeDialogComposableProviderKt$$ExternalSyntheticLambda1
            r10.<init>()
            r10.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r10)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.settings.brightness.ComposeDialogComposableProviderKt.BrightnessSliderForDialog(com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel$Factory, androidx.compose.runtime.Composer, int):void");
    }
}
