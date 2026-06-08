package com.android.systemui.screenshot.scroll;

import android.provider.Settings;
import android.view.IScrollCaptureConnection;
import android.view.ScrollCaptureResponse;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrollCaptureController$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ ScrollCaptureController f$0;
    public /* synthetic */ ScrollCaptureResponse f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ScrollCaptureController scrollCaptureController = this.f$0;
        ScrollCaptureResponse scrollCaptureResponse = this.f$1;
        float f = Settings.Secure.getFloat(scrollCaptureController.mContext.getContentResolver(), "screenshot.scroll_max_pages", 3.0f);
        ScrollCaptureClient scrollCaptureClient = scrollCaptureController.mClient;
        IScrollCaptureConnection connection = scrollCaptureResponse.getConnection();
        ScrollCaptureClient$$ExternalSyntheticLambda0 scrollCaptureClient$$ExternalSyntheticLambda0 = new ScrollCaptureClient$$ExternalSyntheticLambda0();
        scrollCaptureClient$$ExternalSyntheticLambda0.f$0 = scrollCaptureClient;
        scrollCaptureClient$$ExternalSyntheticLambda0.f$1 = connection;
        scrollCaptureClient$$ExternalSyntheticLambda0.f$2 = scrollCaptureResponse;
        scrollCaptureClient$$ExternalSyntheticLambda0.f$3 = f;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(scrollCaptureClient$$ExternalSyntheticLambda0);
        scrollCaptureController.mSessionFuture = future;
        ScrollCaptureController$$ExternalSyntheticLambda0 scrollCaptureController$$ExternalSyntheticLambda0 = new ScrollCaptureController$$ExternalSyntheticLambda0(0);
        scrollCaptureController$$ExternalSyntheticLambda0.f$0 = scrollCaptureController;
        VarHandle.storeStoreFence();
        future.delegate.addListener(scrollCaptureController$$ExternalSyntheticLambda0, scrollCaptureController.mContext.getMainExecutor());
    }
}
