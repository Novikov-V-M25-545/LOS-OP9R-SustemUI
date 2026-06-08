package com.android.systemui.accessibility;

import android.animation.ValueAnimator;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationConnectionImpl$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ MagnificationConnectionImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        MagnificationConnectionImpl magnificationConnectionImpl = this.f$0;
        int i = this.f$1;
        boolean z = this.f$2;
        FullscreenMagnificationController fullscreenMagnificationController = (FullscreenMagnificationController) magnificationConnectionImpl.mMagnification.mFullscreenMagnificationControllerSupplier.get(i);
        if (fullscreenMagnificationController != null) {
            if (!z) {
                int state = fullscreenMagnificationController.getState();
                if (state == 1 || state == 0) {
                    return;
                }
                fullscreenMagnificationController.setState(1);
                ValueAnimator valueAnimatorCreateHideTargetAnimator = fullscreenMagnificationController.createHideTargetAnimator(fullscreenMagnificationController.mFullscreenBorder);
                fullscreenMagnificationController.mShowHideBorderAnimator = valueAnimatorCreateHideTargetAnimator;
                valueAnimatorCreateHideTargetAnimator.start();
                return;
            }
            int state2 = fullscreenMagnificationController.getState();
            if (state2 == 2 || state2 == 3) {
                return;
            }
            fullscreenMagnificationController.setState(2);
            ValueAnimator valueAnimator = fullscreenMagnificationController.mShowHideBorderAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            fullscreenMagnificationController.onConfigurationChanged(fullscreenMagnificationController.mContext.getResources().getConfiguration());
            fullscreenMagnificationController.mContext.registerComponentCallbacks(fullscreenMagnificationController);
            if (fullscreenMagnificationController.mSurfaceControlViewHost == null) {
                View viewInflate = LayoutInflater.from(fullscreenMagnificationController.mContext).inflate(R.layout.fullscreen_magnification_border, (ViewGroup) null);
                fullscreenMagnificationController.mFullscreenBorder = viewInflate;
                viewInflate.setAlpha(0.0f);
                SurfaceControlViewHost surfaceControlViewHost = (SurfaceControlViewHost) fullscreenMagnificationController.mScvhSupplier.get();
                fullscreenMagnificationController.mSurfaceControlViewHost = surfaceControlViewHost;
                View view = fullscreenMagnificationController.mFullscreenBorder;
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(fullscreenMagnificationController.mWindowBounds.width() + (fullscreenMagnificationController.mBorderOffset * 2), fullscreenMagnificationController.mWindowBounds.height() + (fullscreenMagnificationController.mBorderOffset * 2), 2032, 40, -2);
                layoutParams.setTrustedOverlay();
                surfaceControlViewHost.setView(view, layoutParams);
                fullscreenMagnificationController.mBorderSurfaceControl = fullscreenMagnificationController.mSurfaceControlViewHost.getSurfacePackage().getSurfaceControl();
                try {
                    fullscreenMagnificationController.mIWindowManager.watchRotation(fullscreenMagnificationController.mRotationWatcher, 0);
                } catch (Exception e) {
                    Log.w("FullscreenMagController", "Failed to register rotation watcher", e);
                }
                fullscreenMagnificationController.applyCornerRadiusToBorder();
                fullscreenMagnificationController.mShouldAttachOverlay = true;
            }
            SurfaceControl.Transaction transaction = fullscreenMagnificationController.mTransaction;
            Executor executor = fullscreenMagnificationController.mExecutor;
            FullscreenMagnificationController$$ExternalSyntheticLambda2 fullscreenMagnificationController$$ExternalSyntheticLambda2 = new FullscreenMagnificationController$$ExternalSyntheticLambda2();
            fullscreenMagnificationController$$ExternalSyntheticLambda2.f$0 = fullscreenMagnificationController;
            VarHandle.storeStoreFence();
            SurfaceControl.Transaction transactionAddTransactionCommittedListener = transaction.addTransactionCommittedListener(executor, fullscreenMagnificationController$$ExternalSyntheticLambda2);
            SurfaceControl surfaceControl = fullscreenMagnificationController.mBorderSurfaceControl;
            float f = -fullscreenMagnificationController.mBorderOffset;
            transactionAddTransactionCommittedListener.setPosition(surfaceControl, f, f).setLayer(fullscreenMagnificationController.mBorderSurfaceControl, Integer.MAX_VALUE).show(fullscreenMagnificationController.mBorderSurfaceControl).apply();
            if (fullscreenMagnificationController.mShouldAttachOverlay) {
                fullscreenMagnificationController.mAccessibilityManager.attachAccessibilityOverlayToDisplay(fullscreenMagnificationController.mDisplayId, fullscreenMagnificationController.mBorderSurfaceControl);
                fullscreenMagnificationController.mShouldAttachOverlay = false;
            }
            fullscreenMagnificationController.mDisplayManager.registerDisplayListener(fullscreenMagnificationController.mDisplayListener, fullscreenMagnificationController.mHandler);
            if (fullscreenMagnificationController.mFullscreenBorder == null) {
                return;
            }
            fullscreenMagnificationController.mSurfaceControlViewHost.getRootSurfaceControl().setTouchableRegion(FullscreenMagnificationController.sEmptyRegion);
        }
    }
}
