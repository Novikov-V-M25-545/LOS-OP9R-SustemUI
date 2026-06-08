package com.android.systemui.screenshot.scroll;

import android.util.Log;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.ScreenshotEvent;
import com.android.systemui.screenshot.scroll.ScrollCaptureClient;
import com.android.systemui.screenshot.scroll.ScrollCaptureController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrollCaptureController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrollCaptureController f$0;

    public /* synthetic */ ScrollCaptureController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ScrollCaptureController scrollCaptureController = this.f$0;
        switch (i) {
            case 0:
                try {
                    scrollCaptureController.mSession = (ScrollCaptureClient.SessionWrapper) scrollCaptureController.mSessionFuture.delegate.get();
                    scrollCaptureController.mEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_STARTED, 0, scrollCaptureController.mWindowOwner);
                    scrollCaptureController.requestNextTile(0);
                } catch (InterruptedException | ExecutionException e) {
                    Log.e("Screenshot", "session start failed!");
                    CallbackToFutureAdapter.Completer completer = scrollCaptureController.mCaptureCompleter;
                    if (completer != null) {
                        completer.setException(e);
                    }
                    scrollCaptureController.mEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_FAILURE, 0, scrollCaptureController.mWindowOwner);
                    return;
                }
                break;
            case 1:
                try {
                    scrollCaptureController.onCaptureResult((ScrollCaptureClient.CaptureResult) scrollCaptureController.mTileFuture.delegate.get());
                } catch (InterruptedException | ExecutionException e2) {
                    Log.e("Screenshot", "requestTile failed!", e2);
                    CallbackToFutureAdapter.Completer completer2 = scrollCaptureController.mCaptureCompleter;
                    if (completer2 != null) {
                        completer2.setException(e2);
                        return;
                    }
                    return;
                } catch (CancellationException unused) {
                    Log.e("Screenshot", "requestTile cancelled");
                    return;
                }
                break;
            case 2:
                CallbackToFutureAdapter.Completer completer3 = scrollCaptureController.mCaptureCompleter;
                if (completer3 != null) {
                    completer3.set(new ScrollCaptureController.LongScreenshot(scrollCaptureController.mSession, scrollCaptureController.mImageTileSet));
                }
                break;
            default:
                scrollCaptureController.mCancelled = true;
                CallbackToFutureAdapter.SafeFuture safeFuture = scrollCaptureController.mSessionFuture;
                if (safeFuture != null) {
                    safeFuture.cancel(true);
                }
                CallbackToFutureAdapter.SafeFuture safeFuture2 = scrollCaptureController.mTileFuture;
                if (safeFuture2 != null) {
                    safeFuture2.cancel(true);
                }
                ScrollCaptureClient.SessionWrapper sessionWrapper = scrollCaptureController.mSession;
                if (sessionWrapper != null) {
                    Log.d("Screenshot", "end()");
                    ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1 scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1 = new ScrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1(1);
                    scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1.f$0 = sessionWrapper;
                    VarHandle.storeStoreFence();
                    CallbackToFutureAdapter.getFuture(scrollCaptureClient$SessionWrapper$$ExternalSyntheticLambda1);
                }
                scrollCaptureController.mEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_FAILURE, 0, scrollCaptureController.mWindowOwner);
                break;
        }
    }
}
