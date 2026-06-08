package com.android.systemui.screenshot.scroll;

import android.util.Log;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.ScreenshotController;
import com.android.systemui.screenshot.ScreenshotController$executeBatchScrollCapture$1;
import com.android.systemui.screenshot.ScreenshotController$reloadAssets$1;
import com.android.systemui.screenshot.scroll.ScrollCaptureController;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScrollCaptureExecutor$executeBatchScrollCapture$1$1 implements Runnable {
    public /* synthetic */ ScreenshotController$executeBatchScrollCapture$1 $onCaptureComplete;
    public /* synthetic */ ScreenshotController.AnonymousClass1 $onFailure;
    public /* synthetic */ CallbackToFutureAdapter.SafeFuture $this_apply;
    public /* synthetic */ ScreenshotController$reloadAssets$1 $transition;
    public /* synthetic */ ScrollCaptureExecutor this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th;
        Object obj;
        Object objCreateFailure;
        CallbackToFutureAdapter.SafeFuture safeFuture = this.$this_apply;
        ScreenshotController.AnonymousClass1 anonymousClass1 = this.$onFailure;
        ScrollCaptureController.LongScreenshot longScreenshot = null;
        try {
            obj = safeFuture.delegate.get();
            try {
                objCreateFailure = Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                objCreateFailure = ResultKt.createFailure(th);
            }
        } catch (Throwable th3) {
            th = th3;
            obj = null;
        }
        Throwable thM2649exceptionOrNullimpl = Result.m2649exceptionOrNullimpl(objCreateFailure);
        if (thM2649exceptionOrNullimpl != null) {
            Log.e("ScrollCaptureExecutor", "Caught exception", thM2649exceptionOrNullimpl);
            anonymousClass1.run();
        } else {
            ScrollCaptureController.LongScreenshot longScreenshot2 = (ScrollCaptureController.LongScreenshot) obj;
            if (longScreenshot2 == null || longScreenshot2.getHeight() != 0) {
                longScreenshot = longScreenshot2;
            } else {
                anonymousClass1.run();
            }
        }
        if (longScreenshot != null) {
            LongScreenshotData longScreenshotData = this.this$0.longScreenshotHolder;
            ScreenshotController$executeBatchScrollCapture$1 screenshotController$executeBatchScrollCapture$1 = this.$onCaptureComplete;
            ScreenshotController$reloadAssets$1 screenshotController$reloadAssets$1 = this.$transition;
            longScreenshotData.mNeedsMagnification = true;
            longScreenshotData.mLongScreenshot.set(longScreenshot);
            ScrollCaptureExecutor$executeBatchScrollCapture$1$1$1$1 scrollCaptureExecutor$executeBatchScrollCapture$1$1$1$1 = new ScrollCaptureExecutor$executeBatchScrollCapture$1$1$1$1();
            scrollCaptureExecutor$executeBatchScrollCapture$1$1$1$1.$transition = screenshotController$reloadAssets$1;
            scrollCaptureExecutor$executeBatchScrollCapture$1$1$1$1.$it = longScreenshot;
            VarHandle.storeStoreFence();
            longScreenshotData.mTransitionDestinationCallback.set(scrollCaptureExecutor$executeBatchScrollCapture$1$1$1$1);
            screenshotController$executeBatchScrollCapture$1.run();
        }
    }
}
