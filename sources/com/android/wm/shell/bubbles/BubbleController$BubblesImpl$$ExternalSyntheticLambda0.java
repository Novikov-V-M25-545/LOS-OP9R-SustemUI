package com.android.wm.shell.bubbles;

import android.os.RemoteException;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.ViewRootImpl;
import android.window.ScreenCaptureInternal;
import com.android.wm.shell.bubbles.BubbleController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$BubblesImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BubbleController.BubblesImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ ScreenCaptureInternal.SynchronousScreenCaptureListener f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ViewRootImpl viewRootImpl;
        SurfaceControl surfaceControl;
        BubbleController.BubblesImpl bubblesImpl = this.f$0;
        int i = this.f$1;
        ScreenCaptureInternal.SynchronousScreenCaptureListener synchronousScreenCaptureListener = this.f$2;
        BubbleController bubbleController = bubblesImpl.this$0;
        bubbleController.getClass();
        try {
            BubbleStackView bubbleStackView = bubbleController.mStackView;
            ScreenCaptureInternal.CaptureArgs captureArgsBuild = null;
            if (bubbleStackView == null) {
                bubbleStackView = null;
            }
            if (bubbleStackView != null && (viewRootImpl = bubbleStackView.getViewRootImpl()) != null && (surfaceControl = viewRootImpl.getSurfaceControl()) != null) {
                captureArgsBuild = new ScreenCaptureInternal.CaptureArgs.Builder().setExcludeLayers(new SurfaceControl[]{surfaceControl}).build();
            }
            bubbleController.mWmService.captureDisplay(i, captureArgsBuild, synchronousScreenCaptureListener);
        } catch (RemoteException unused) {
            Log.e("Bubbles", "Failed to capture screenshot");
        }
    }
}
