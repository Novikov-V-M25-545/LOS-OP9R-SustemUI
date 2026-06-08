package com.android.wm.shell.startingsurface;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.startingsurface.StartingSurfaceDrawer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowlessSnapshotWindowCreator {
    public Context mContext;
    public DisplayManager mDisplayManager;
    public SplashscreenContentDrawer mSplashscreenContentDrawer;
    public StartingSurfaceDrawer.StartingWindowRecordManager mStartingWindowRecordManager;
    public TransactionPool mTransactionPool;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SnapshotWindowRecord extends StartingSurfaceDrawer.SnapshotRecord {
        public SurfaceControl mChildSurface;
        public final boolean mHasImeSurface;
        public SurfaceControl mRootSurface;
        public SurfaceControlViewHost mViewHost;

        public SnapshotWindowRecord(SurfaceControlViewHost surfaceControlViewHost, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, int i, boolean z, int i2, ShellExecutor shellExecutor, int i3, StartingSurfaceDrawer.StartingWindowRecordManager startingWindowRecordManager) {
            super(i2, shellExecutor, i3, startingWindowRecordManager);
            this.mViewHost = surfaceControlViewHost;
            this.mRootSurface = surfaceControl;
            this.mChildSurface = surfaceControl2;
            this.mBGColor = i;
            this.mHasImeSurface = z;
        }

        @Override // com.android.wm.shell.startingsurface.StartingSurfaceDrawer.SnapshotRecord
        public final boolean hasImeSurface() {
            return this.mHasImeSurface;
        }

        @Override // com.android.wm.shell.startingsurface.StartingSurfaceDrawer.SnapshotRecord
        public final void removeImmediately() {
            super.removeImmediately();
            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(233L);
            final SurfaceControl.Transaction transactionAcquire = WindowlessSnapshotWindowCreator.this.mTransactionPool.acquire();
            WindowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0 windowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0 = new WindowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0();
            windowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0.f$0 = this;
            windowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0.f$1 = valueAnimatorOfFloat;
            windowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0.f$2 = transactionAcquire;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(windowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.startingsurface.WindowlessSnapshotWindowCreator.SnapshotWindowRecord.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    WindowlessSnapshotWindowCreator.this.mTransactionPool.release(transactionAcquire);
                    SnapshotWindowRecord snapshotWindowRecord = SnapshotWindowRecord.this;
                    if (snapshotWindowRecord.mChildSurface != null) {
                        SurfaceControl.Transaction transactionAcquire2 = WindowlessSnapshotWindowCreator.this.mTransactionPool.acquire();
                        transactionAcquire2.remove(SnapshotWindowRecord.this.mChildSurface).apply();
                        WindowlessSnapshotWindowCreator.this.mTransactionPool.release(transactionAcquire2);
                        SnapshotWindowRecord.this.mChildSurface = null;
                    }
                    SurfaceControl surfaceControl = SnapshotWindowRecord.this.mRootSurface;
                    if (surfaceControl != null && surfaceControl.isValid()) {
                        SnapshotWindowRecord.this.mRootSurface.release();
                    }
                    SnapshotWindowRecord snapshotWindowRecord2 = SnapshotWindowRecord.this;
                    snapshotWindowRecord2.mRootSurface = null;
                    SurfaceControlViewHost surfaceControlViewHost = snapshotWindowRecord2.mViewHost;
                    if (surfaceControlViewHost != null) {
                        surfaceControlViewHost.release();
                        SnapshotWindowRecord.this.mViewHost = null;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    SurfaceControl surfaceControl = SnapshotWindowRecord.this.mChildSurface;
                    if (surfaceControl == null || !surfaceControl.isValid()) {
                        valueAnimatorOfFloat.cancel();
                    }
                }
            });
            valueAnimatorOfFloat.start();
        }
    }
}
