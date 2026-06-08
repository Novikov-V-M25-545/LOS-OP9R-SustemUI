package com.android.systemui.screenshot.appclips;

import android.graphics.Bitmap;
import android.util.Log;
import com.android.internal.infra.ServiceConnector;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AppClipsViewModel f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmapWrapHardwareBuffer;
        AppClipsViewModel appClipsViewModel = this.f$0;
        int i = this.f$1;
        AppClipsCrossProcessHelper appClipsCrossProcessHelper = appClipsViewModel.mAppClipsCrossProcessHelper;
        appClipsCrossProcessHelper.getClass();
        try {
            ServiceConnector serviceConnector = appClipsCrossProcessHelper.mProxyConnector;
            AppClipsCrossProcessHelper$$ExternalSyntheticLambda1 appClipsCrossProcessHelper$$ExternalSyntheticLambda1 = new AppClipsCrossProcessHelper$$ExternalSyntheticLambda1();
            appClipsCrossProcessHelper$$ExternalSyntheticLambda1.f$0 = i;
            VarHandle.storeStoreFence();
            ScreenshotHardwareBufferInternal screenshotHardwareBufferInternal = (ScreenshotHardwareBufferInternal) serviceConnector.postForResult(appClipsCrossProcessHelper$$ExternalSyntheticLambda1).get();
            bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(screenshotHardwareBufferInternal.mHardwareBuffer, screenshotHardwareBufferInternal.mParcelableColorSpace.getColorSpace());
            screenshotHardwareBufferInternal.mHardwareBuffer.close();
        } catch (Exception e) {
            Log.e("AppClipsCrossProcessHelper", String.format("Error while capturing a screenshot of displayId %d", Integer.valueOf(i)), e);
            bitmapWrapHardwareBuffer = null;
        }
        Executor executor = appClipsViewModel.mMainExecutor;
        AppClipsViewModel$$ExternalSyntheticLambda2 appClipsViewModel$$ExternalSyntheticLambda2 = new AppClipsViewModel$$ExternalSyntheticLambda2(1);
        appClipsViewModel$$ExternalSyntheticLambda2.f$0 = appClipsViewModel;
        appClipsViewModel$$ExternalSyntheticLambda2.f$1 = bitmapWrapHardwareBuffer;
        VarHandle.storeStoreFence();
        executor.execute(appClipsViewModel$$ExternalSyntheticLambda2);
    }
}
