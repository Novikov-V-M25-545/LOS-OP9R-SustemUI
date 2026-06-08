package com.android.systemui.screencapture.ui;

import androidx.compose.ui.graphics.TransformOriginKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ScreenCaptureUiKt {
    public static final long scaleTransformOrigin = TransformOriginKt.TransformOrigin(0.5f, 0.0f);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$observeBack(android.view.Window r4, com.android.systemui.screencapture.ui.ScreenCaptureUi$onAttach$2$1$2$1.AnonymousClass1 r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            boolean r0 = r6 instanceof com.android.systemui.screencapture.ui.ScreenCaptureUiKt$observeBack$1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.screencapture.ui.ScreenCaptureUiKt$observeBack$1 r0 = (com.android.systemui.screencapture.ui.ScreenCaptureUiKt$observeBack$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.ui.ScreenCaptureUiKt$observeBack$1 r0 = new com.android.systemui.screencapture.ui.ScreenCaptureUiKt$observeBack$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            java.lang.Object r4 = r0.L$1
            r5 = r4
            android.window.OnBackInvokedCallback r5 = (android.window.OnBackInvokedCallback) r5
            java.lang.Object r4 = r0.L$0
            android.view.Window r4 = (android.view.Window) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L3d
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L3d
            r6.<init>()     // Catch: java.lang.Throwable -> L3d
            throw r6     // Catch: java.lang.Throwable -> L3d
        L3d:
            r6 = move-exception
            goto L60
        L3f:
            kotlin.ResultKt.throwOnFailure(r6)
            android.content.Context r6 = r4.getContext()
            boolean r6 = android.window.WindowOnBackInvokedDispatcher.isOnBackInvokedCallbackEnabled(r6)
            if (r6 != 0) goto L4f
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L4f:
            android.window.OnBackInvokedDispatcher r6 = r4.getOnBackInvokedDispatcher()
            r6.registerSystemOnBackInvokedCallback(r5)
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L3d
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L3d
            r0.label = r3     // Catch: java.lang.Throwable -> L3d
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)     // Catch: java.lang.Throwable -> L3d
            return r1
        L60:
            android.window.OnBackInvokedDispatcher r4 = r4.getOnBackInvokedDispatcher()
            r4.unregisterOnBackInvokedCallback(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.ui.ScreenCaptureUiKt.access$observeBack(android.view.Window, com.android.systemui.screencapture.ui.ScreenCaptureUi$onAttach$2$1$2$1$1, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
