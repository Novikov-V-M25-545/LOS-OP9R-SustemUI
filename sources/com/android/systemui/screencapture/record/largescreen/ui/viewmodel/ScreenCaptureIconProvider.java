package com.android.systemui.screencapture.record.largescreen.ui.viewmodel;

import android.content.Context;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureIconProvider {
    public StateFlowImpl _icons;
    public Context context;
    public ReadonlyStateFlow icons;
    public CoroutineContext uiBackgroundContext;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$loadIcon(com.android.systemui.screencapture.record.largescreen.ui.viewmodel.ScreenCaptureIconProvider r5, int r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.lang.Throwable {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof com.android.systemui.screencapture.record.largescreen.ui.viewmodel.ScreenCaptureIconProvider$loadIcon$1
            if (r0 == 0) goto L16
            r0 = r7
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.ScreenCaptureIconProvider$loadIcon$1 r0 = (com.android.systemui.screencapture.record.largescreen.ui.viewmodel.ScreenCaptureIconProvider$loadIcon$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.ScreenCaptureIconProvider$loadIcon$1 r0 = new com.android.systemui.screencapture.record.largescreen.ui.viewmodel.ScreenCaptureIconProvider$loadIcon$1
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            int r6 = r0.I$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4a
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.coroutines.CoroutineContext r7 = r5.uiBackgroundContext
            com.android.systemui.screencapture.record.largescreen.ui.viewmodel.ScreenCaptureIconProvider$loadIcon$drawable$1 r2 = new com.android.systemui.screencapture.record.largescreen.ui.viewmodel.ScreenCaptureIconProvider$loadIcon$drawable$1
            r2.<init>(r5, r6, r3)
            r0.I$0 = r6
            r0.label = r4
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L4a
            return r1
        L4a:
            android.graphics.drawable.Drawable r7 = (android.graphics.drawable.Drawable) r7
            com.android.systemui.common.shared.model.Icon$Loaded r5 = new com.android.systemui.common.shared.model.Icon$Loaded
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r6)
            r6 = 8
            r5.<init>(r7, r3, r0, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.viewmodel.ScreenCaptureIconProvider.access$loadIcon(com.android.systemui.screencapture.record.largescreen.ui.viewmodel.ScreenCaptureIconProvider, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
