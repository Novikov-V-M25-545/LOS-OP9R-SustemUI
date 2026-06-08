package com.android.systemui.screenshot.scroll;

import android.graphics.Rect;
import android.util.Log;
import android.view.ScrollCaptureResponse;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.ScreenshotController$$ExternalSyntheticLambda1;
import com.android.systemui.screenshot.ScreenshotController$executeBatchScrollCapture$1;
import com.android.systemui.screenshot.scroll.LongScreenshotData;
import com.android.systemui.screenshot.scroll.ScrollCaptureController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScrollCaptureExecutor$executeBatchScrollCapture$2 implements Runnable {
    public /* synthetic */ Object $longScreenshot;
    public /* synthetic */ Object $onCaptureComplete;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrollCaptureExecutor this$0;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.scroll.ScrollCaptureExecutor$executeBatchScrollCapture$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements LongScreenshotData.TransitionDestination {
        public /* synthetic */ ScrollCaptureController.BitmapScreenshot $longScreenshot;

        @Override // com.android.systemui.screenshot.scroll.LongScreenshotData.TransitionDestination
        public final void setTransitionDestination(Rect rect, LongScreenshotActivity$$ExternalSyntheticLambda4 longScreenshotActivity$$ExternalSyntheticLambda4) {
            longScreenshotActivity$$ExternalSyntheticLambda4.run();
        }
    }

    public /* synthetic */ ScrollCaptureExecutor$executeBatchScrollCapture$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                LongScreenshotData longScreenshotData = this.this$0.longScreenshotHolder;
                longScreenshotData.mNeedsMagnification = false;
                longScreenshotData.mLongScreenshot.set((ScrollCaptureController.BitmapScreenshot) this.$longScreenshot);
                LongScreenshotData longScreenshotData2 = this.this$0.longScreenshotHolder;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                VarHandle.storeStoreFence();
                longScreenshotData2.mTransitionDestinationCallback.set(anonymousClass1);
                ((ScreenshotController$executeBatchScrollCapture$1) this.$onCaptureComplete).run();
                break;
            default:
                ScrollCaptureExecutor scrollCaptureExecutor = this.this$0;
                CallbackToFutureAdapter.SafeFuture safeFuture = (CallbackToFutureAdapter.SafeFuture) this.$longScreenshot;
                ScrollCaptureResponse scrollCaptureResponse = null;
                try {
                    ScrollCaptureResponse scrollCaptureResponse2 = scrollCaptureExecutor.lastScrollCaptureResponse;
                    if (scrollCaptureResponse2 != null) {
                        scrollCaptureResponse2.close();
                    }
                    scrollCaptureExecutor.lastScrollCaptureResponse = null;
                    if (!safeFuture.isCancelled()) {
                        Object obj = safeFuture.delegate.get();
                        scrollCaptureExecutor.lastScrollCaptureResponse = (ScrollCaptureResponse) obj;
                        ScrollCaptureResponse scrollCaptureResponse3 = (ScrollCaptureResponse) obj;
                        if (scrollCaptureResponse3.isConnected()) {
                            Log.d("ScrollCaptureExecutor", "ScrollCapture: connected to window [" + scrollCaptureResponse3.getWindowTitle() + "]");
                            scrollCaptureResponse = scrollCaptureResponse3;
                        } else {
                            Log.d("ScrollCaptureExecutor", "ScrollCapture: " + scrollCaptureResponse3.getDescription() + " [" + scrollCaptureResponse3.getWindowTitle() + "]");
                        }
                    }
                } catch (InterruptedException e) {
                    Log.e("ScrollCaptureExecutor", "requestScrollCapture interrupted", e);
                } catch (ExecutionException e2) {
                    Log.e("ScrollCaptureExecutor", "requestScrollCapture failed", e2);
                }
                if (scrollCaptureResponse != null) {
                    ((ScreenshotController$$ExternalSyntheticLambda1) this.$onCaptureComplete).invoke(scrollCaptureResponse);
                }
                break;
        }
    }
}
