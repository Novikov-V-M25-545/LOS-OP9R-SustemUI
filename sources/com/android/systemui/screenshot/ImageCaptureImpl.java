package com.android.systemui.screenshot;

import android.app.IActivityTaskManager;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.IWindowManager;
import android.window.ScreenCaptureInternal;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ImageCaptureImpl {
    public final CoroutineDispatcher bgContext;
    public final IWindowManager windowManager;

    public ImageCaptureImpl(IWindowManager iWindowManager, IActivityTaskManager iActivityTaskManager, CoroutineDispatcher coroutineDispatcher) {
        this.windowManager = iWindowManager;
        this.bgContext = coroutineDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object captureTask$suspendImpl(com.android.systemui.screenshot.ImageCaptureImpl r5, int r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.lang.Throwable {
        /*
            boolean r0 = r7 instanceof com.android.systemui.screenshot.ImageCaptureImpl$captureTask$1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.screenshot.ImageCaptureImpl$captureTask$1 r0 = (com.android.systemui.screenshot.ImageCaptureImpl$captureTask$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenshot.ImageCaptureImpl$captureTask$1 r0 = new com.android.systemui.screenshot.ImageCaptureImpl$captureTask$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r5 = r0.L$0
            com.android.systemui.screenshot.ImageCaptureImpl r5 = (com.android.systemui.screenshot.ImageCaptureImpl) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4b
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.CoroutineDispatcher r7 = r5.bgContext
            com.android.systemui.screenshot.ImageCaptureImpl$captureTask$snapshot$1 r2 = new com.android.systemui.screenshot.ImageCaptureImpl$captureTask$snapshot$1
            r2.<init>(r6, r5, r4)
            r0.L$0 = r4
            r0.I$0 = r6
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r7 != r1) goto L4b
            return r1
        L4b:
            android.window.TaskSnapshot r7 = (android.window.TaskSnapshot) r7
            if (r7 != 0) goto L50
            return r4
        L50:
            android.graphics.Bitmap r5 = r7.wrapToBitmap()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenshot.ImageCaptureImpl.captureTask$suspendImpl(com.android.systemui.screenshot.ImageCaptureImpl, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Bitmap captureDisplay(int i, Rect rect) {
        ScreenCaptureInternal.CaptureArgs captureArgsBuild = new ScreenCaptureInternal.CaptureArgs.Builder().setSourceCrop(rect).build();
        ScreenCaptureInternal.SynchronousScreenCaptureListener synchronousScreenCaptureListenerCreateSyncCaptureListener = ScreenCaptureInternal.createSyncCaptureListener();
        this.windowManager.captureDisplay(i, captureArgsBuild, synchronousScreenCaptureListenerCreateSyncCaptureListener);
        ScreenCaptureInternal.ScreenshotHardwareBuffer buffer = synchronousScreenCaptureListenerCreateSyncCaptureListener.getBuffer();
        if (buffer != null) {
            return buffer.asBitmap();
        }
        return null;
    }
}
