package com.android.wm.shell.startingsurface;

import android.graphics.Paint;
import android.os.RemoteException;
import android.view.IWindowSession;
import android.view.SurfaceControl;
import android.view.ViewRootImpl;
import android.view.WindowRelayoutResult;
import com.android.internal.view.BaseIWindow;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskSnapshotWindow {
    public Paint mBackgroundPaint;
    public SnapshotWindowCreator$$ExternalSyntheticLambda0 mClearWindowHandler;
    public boolean mHasDrawn;
    public boolean mHasImeSurface;
    public int mOrientationOnCreation;
    public int mSeqId;
    public IWindowSession mSession;
    public ShellExecutor mSplashScreenExecutor;
    public Window mWindow;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Window extends BaseIWindow {
        public WeakReference mOuter;

        public final void resized(WindowRelayoutResult windowRelayoutResult, boolean z, boolean z2, int i, boolean z3, boolean z4) {
            TaskSnapshotWindow taskSnapshotWindow = (TaskSnapshotWindow) this.mOuter.get();
            if (taskSnapshotWindow == null) {
                return;
            }
            ShellExecutor shellExecutor = taskSnapshotWindow.mSplashScreenExecutor;
            TaskSnapshotWindow$Window$$ExternalSyntheticLambda0 taskSnapshotWindow$Window$$ExternalSyntheticLambda0 = new TaskSnapshotWindow$Window$$ExternalSyntheticLambda0();
            taskSnapshotWindow$Window$$ExternalSyntheticLambda0.f$0 = windowRelayoutResult;
            taskSnapshotWindow$Window$$ExternalSyntheticLambda0.f$1 = taskSnapshotWindow;
            taskSnapshotWindow$Window$$ExternalSyntheticLambda0.f$2 = z;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(taskSnapshotWindow$Window$$ExternalSyntheticLambda0);
        }
    }

    public final void clearWindowSynced() {
        ((HandlerExecutor) this.mSplashScreenExecutor).executeDelayed(this.mClearWindowHandler, 0L);
    }

    public final void reportDrawn() {
        try {
            this.mSession.finishDrawing(this.mWindow, (SurfaceControl.Transaction) null, ViewRootImpl.NoPreloadHolder.sAlwaysSeqId ? this.mSeqId : Integer.MAX_VALUE);
        } catch (RemoteException unused) {
            clearWindowSynced();
        }
    }
}
