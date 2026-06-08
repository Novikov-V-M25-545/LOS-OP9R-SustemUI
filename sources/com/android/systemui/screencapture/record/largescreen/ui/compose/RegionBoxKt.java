package com.android.systemui.screencapture.record.largescreen.ui.compose;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RegionBoxKt {
    /* JADX WARN: Removed duplicated region for block: B:124:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void RegionBox(android.graphics.Rect r29, java.lang.String r30, com.android.systemui.common.shared.model.Icon r31, kotlin.jvm.functions.Function1 r32, kotlin.jvm.functions.Function0 r33, kotlin.jvm.functions.Function1 r34, androidx.compose.ui.Modifier r35, androidx.compose.runtime.Composer r36, int r37) {
        /*
            Method dump skipped, instruction units count: 1595
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt.RegionBox(android.graphics.Rect, java.lang.String, com.android.systemui.common.shared.model.Icon, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /* JADX INFO: renamed from: ResizeHandle-uFdPcIQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m2546ResizeHandleuFdPcIQ(float r6, float r7, androidx.compose.ui.Modifier r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            r0 = 1725802295(0x66dda737, float:5.2336378E23)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            boolean r0 = r9.changed(r8)
            if (r0 == 0) goto L10
            r0 = 256(0x100, float:3.59E-43)
            goto L12
        L10:
            r0 = 128(0x80, float:1.8E-43)
        L12:
            r10 = r10 | r0
            r0 = r10 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L1d
            r0 = r2
            goto L1e
        L1d:
            r0 = r3
        L1e:
            r10 = r10 & r2
            boolean r10 = r9.shouldExecute(r0, r10)
            if (r10 == 0) goto L9d
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L30
            java.lang.String r10 = "com.android.systemui.screencapture.record.largescreen.ui.compose.ResizeHandle (RegionBox.kt:781)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r10)
        L30:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L3b
            java.lang.String r10 = "androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r10)
        L3b:
            androidx.compose.runtime.StaticProvidableCompositionLocal r10 = androidx.compose.material3.ColorSchemeKt.LocalColorScheme
            java.lang.Object r10 = r9.consume(r10)
            androidx.compose.material3.ColorScheme r10 = (androidx.compose.material3.ColorScheme) r10
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L4c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4c:
            long r0 = r10.primary
            androidx.compose.ui.Modifier r10 = androidx.compose.foundation.layout.SizeKt.m139size3ABfNKs(r8, r7)
            java.lang.Object r2 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r4.getEmpty()
            if (r2 != r5) goto L6b
            com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt$$ExternalSyntheticLambda11 r2 = new com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt$$ExternalSyntheticLambda11
            r2.<init>()
            r2.f$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r2)
        L6b:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier r10 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r10, r2)
            boolean r2 = r9.changed(r0)
            java.lang.Object r5 = r9.rememberedValue()
            if (r2 != 0) goto L81
            java.lang.Object r2 = r4.getEmpty()
            if (r5 != r2) goto L8e
        L81:
            com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt$$ExternalSyntheticLambda12 r5 = new com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt$$ExternalSyntheticLambda12
            r5.<init>()
            r5.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r5)
        L8e:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.foundation.CanvasKt.Canvas(r10, r5, r9, r3)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto La0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto La0
        L9d:
            r9.skipToGroupEnd()
        La0:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto Lb7
            com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt$$ExternalSyntheticLambda13 r10 = new com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt$$ExternalSyntheticLambda13
            r10.<init>()
            r10.f$0 = r6
            r10.f$1 = r7
            r10.f$2 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r10)
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt.m2546ResizeHandleuFdPcIQ(float, float, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.input.pointer.PointerIcon rememberSystemPointerIcon(androidx.compose.runtime.Composer r3, int r4) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "com.android.systemui.screencapture.record.largescreen.ui.compose.rememberSystemPointerIcon (RegionBox.kt:854)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        Lb:
            androidx.compose.runtime.StaticProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.LocalContext
            java.lang.Object r0 = r3.consume(r0)
            android.content.Context r0 = (android.content.Context) r0
            boolean r1 = r3.changed(r0)
            java.lang.Object r2 = r3.rememberedValue()
            if (r1 != 0) goto L25
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L36
        L25:
            android.view.PointerIcon r4 = android.view.PointerIcon.getSystemIcon(r0, r4)
            androidx.compose.ui.input.pointer.AndroidPointerIcon r2 = new androidx.compose.ui.input.pointer.AndroidPointerIcon
            r2.<init>()
            r2.pointerIcon = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateRememberedValue(r2)
        L36:
            androidx.compose.ui.input.pointer.PointerIcon r2 = (androidx.compose.ui.input.pointer.PointerIcon) r2
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L41
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L41:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.compose.RegionBoxKt.rememberSystemPointerIcon(androidx.compose.runtime.Composer, int):androidx.compose.ui.input.pointer.PointerIcon");
    }
}
