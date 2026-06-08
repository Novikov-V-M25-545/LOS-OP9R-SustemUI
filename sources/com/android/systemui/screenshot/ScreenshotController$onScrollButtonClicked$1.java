package com.android.systemui.screenshot;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Rect;
import android.os.UserHandle;
import android.util.Log;
import android.view.ScrollCaptureResponse;
import android.view.View;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.ScreenshotController;
import com.android.systemui.screenshot.scroll.ScrollCaptureController;
import com.android.systemui.screenshot.scroll.ScrollCaptureController$$ExternalSyntheticLambda3;
import com.android.systemui.screenshot.scroll.ScrollCaptureExecutor;
import com.android.systemui.screenshot.scroll.ScrollCaptureExecutor$executeBatchScrollCapture$1$1;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController;
import com.android.systemui.screenshot.ui.ScreenshotAnimationController$getActionsAnimator$1;
import com.android.systemui.screenshot.ui.ScreenshotShelfView;
import com.android.systemui.screenshot.ui.viewmodel.ScreenshotViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotController$onScrollButtonClicked$1 implements Runnable {
    public /* synthetic */ UserHandle $owner;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrollCaptureResponse $response;
    public /* synthetic */ ScreenshotController this$0;

    public /* synthetic */ ScreenshotController$onScrollButtonClicked$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        int i2 = 0;
        switch (this.$r8$classId) {
            case 0:
                ScreenshotController screenshotController = this.this$0;
                ScrollCaptureResponse scrollCaptureResponse = this.$response;
                UserHandle userHandle = this.$owner;
                ScrollCaptureExecutor scrollCaptureExecutor = screenshotController.scrollCaptureExecutor;
                ScreenshotController$executeBatchScrollCapture$1 screenshotController$executeBatchScrollCapture$1 = new ScreenshotController$executeBatchScrollCapture$1(i2);
                screenshotController$executeBatchScrollCapture$1.this$0 = screenshotController;
                screenshotController$executeBatchScrollCapture$1.$owner = userHandle;
                VarHandle.storeStoreFence();
                ScreenshotController.AnonymousClass1 anonymousClass1 = new ScreenshotController.AnonymousClass1(i);
                anonymousClass1.this$0 = screenshotController;
                VarHandle.storeStoreFence();
                ScreenshotController$reloadAssets$1 screenshotController$reloadAssets$1 = new ScreenshotController$reloadAssets$1();
                screenshotController$reloadAssets$1.this$0 = screenshotController;
                VarHandle.storeStoreFence();
                scrollCaptureExecutor.lastScrollCaptureResponse = null;
                CallbackToFutureAdapter.SafeFuture safeFuture = scrollCaptureExecutor.longScreenshotFuture;
                if (safeFuture != null) {
                    safeFuture.cancel(true);
                }
                ScrollCaptureController scrollCaptureController = scrollCaptureExecutor.scrollCaptureController;
                scrollCaptureController.mCancelled = false;
                ScrollCaptureController$$ExternalSyntheticLambda3 scrollCaptureController$$ExternalSyntheticLambda3 = new ScrollCaptureController$$ExternalSyntheticLambda3();
                scrollCaptureController$$ExternalSyntheticLambda3.f$0 = scrollCaptureController;
                scrollCaptureController$$ExternalSyntheticLambda3.f$1 = scrollCaptureResponse;
                VarHandle.storeStoreFence();
                CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(scrollCaptureController$$ExternalSyntheticLambda3);
                ScrollCaptureExecutor$executeBatchScrollCapture$1$1 scrollCaptureExecutor$executeBatchScrollCapture$1$1 = new ScrollCaptureExecutor$executeBatchScrollCapture$1$1();
                scrollCaptureExecutor$executeBatchScrollCapture$1$1.this$0 = scrollCaptureExecutor;
                scrollCaptureExecutor$executeBatchScrollCapture$1$1.$this_apply = future;
                scrollCaptureExecutor$executeBatchScrollCapture$1$1.$onFailure = anonymousClass1;
                scrollCaptureExecutor$executeBatchScrollCapture$1$1.$onCaptureComplete = screenshotController$executeBatchScrollCapture$1;
                scrollCaptureExecutor$executeBatchScrollCapture$1$1.$transition = screenshotController$reloadAssets$1;
                VarHandle.storeStoreFence();
                future.delegate.addListener(scrollCaptureExecutor$executeBatchScrollCapture$1$1, scrollCaptureExecutor.mainExecutor);
                scrollCaptureExecutor.longScreenshotFuture = future;
                break;
            default:
                ScreenshotController screenshotController2 = this.this$0;
                UserHandle userHandle2 = this.$owner;
                ScrollCaptureResponse scrollCaptureResponse2 = this.$response;
                screenshotController2.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_REQUESTED, 0, scrollCaptureResponse2.getPackageName());
                Bitmap bitmapCaptureDisplay = screenshotController2.imageCapture.captureDisplay(screenshotController2.display.getDisplayId(), null);
                if (bitmapCaptureDisplay != null) {
                    ScreenshotShelfViewProxy screenshotShelfViewProxy = screenshotController2.viewProxy;
                    ScreenshotController$onScrollButtonClicked$1 screenshotController$onScrollButtonClicked$1 = new ScreenshotController$onScrollButtonClicked$1(i2);
                    screenshotController$onScrollButtonClicked$1.this$0 = screenshotController2;
                    screenshotController$onScrollButtonClicked$1.$response = scrollCaptureResponse2;
                    screenshotController$onScrollButtonClicked$1.$owner = userHandle2;
                    VarHandle.storeStoreFence();
                    View viewFindViewById = screenshotShelfViewProxy.view.findViewById(R.id.screenshot_saving_live_region);
                    viewFindViewById.setContentDescription("");
                    viewFindViewById.setContentDescription("");
                    ScreenshotViewModel screenshotViewModel = screenshotShelfViewProxy.viewModel;
                    screenshotViewModel._scrollingScrim.setValue(bitmapCaptureDisplay);
                    Rect rect = new Rect(scrollCaptureResponse2.getBoundsInWindow());
                    Rect windowBounds = scrollCaptureResponse2.getWindowBounds();
                    rect.offset(windowBounds != null ? windowBounds.left : 0, windowBounds != null ? windowBounds.top : 0);
                    rect.intersect(new Rect(0, 0, screenshotShelfViewProxy.context.getResources().getDisplayMetrics().widthPixels, screenshotShelfViewProxy.context.getResources().getDisplayMetrics().heightPixels));
                    screenshotViewModel._scrollableRect.setValue(rect);
                    ScreenshotAnimationController screenshotAnimationController = screenshotShelfViewProxy.animationController;
                    screenshotAnimationController.scrollingScrim.setImageTintBlendMode(BlendMode.SRC_ATOP);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.3f);
                    ScreenshotAnimationController$getActionsAnimator$1 screenshotAnimationController$getActionsAnimator$1 = new ScreenshotAnimationController$getActionsAnimator$1(1);
                    screenshotAnimationController$getActionsAnimator$1.this$0 = screenshotAnimationController;
                    VarHandle.storeStoreFence();
                    valueAnimatorOfFloat.addUpdateListener(screenshotAnimationController$getActionsAnimator$1);
                    Iterator it = screenshotAnimationController.fadeUI.iterator();
                    while (it.hasNext()) {
                        ((View) it.next()).setAlpha(0.0f);
                    }
                    screenshotAnimationController.screenshotPreview.setAlpha(0.0f);
                    valueAnimatorOfFloat.setDuration(200L);
                    valueAnimatorOfFloat.start();
                    ScreenshotShelfView screenshotShelfView = screenshotShelfViewProxy.view;
                    ScreenshotShelfViewProxy$prepareScrollingTransition$1 screenshotShelfViewProxy$prepareScrollingTransition$1 = new ScreenshotShelfViewProxy$prepareScrollingTransition$1();
                    screenshotShelfViewProxy$prepareScrollingTransition$1.$onTransitionPrepared = screenshotController$onScrollButtonClicked$1;
                    VarHandle.storeStoreFence();
                    screenshotShelfView.post(screenshotShelfViewProxy$prepareScrollingTransition$1);
                } else {
                    Log.e("Screenshot", "Failed to capture current screenshot for scroll transition!");
                }
                break;
        }
    }
}
