package com.android.wm.shell.startingsurface;

import android.util.SparseArray;
import android.view.IWindow;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.StartingWindowRemovalInfo;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StartingSurfaceDrawer {
    public SnapshotWindowCreator mSnapshotWindowCreator;
    public ShellExecutor mSplashScreenExecutor;
    SplashscreenContentDrawer mSplashscreenContentDrawer;
    SplashscreenWindowCreator mSplashscreenWindowCreator;
    StartingWindowRecordManager mWindowRecords;
    StartingWindowRecordManager mWindowlessRecords;
    public WindowlessSnapshotWindowCreator mWindowlessSnapshotWindowCreator;
    public WindowlessSplashWindowCreator mWindowlessSplashWindowCreator;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class SnapshotRecord extends StartingWindowRecord {
        public final int mActivityType;
        public boolean mImeWindowDrawn;
        public final StartingWindowRecordManager mRecordManager;
        public final ShellExecutor mRemoveExecutor;
        public final StartingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0 mScheduledRunnable;
        public final int mTaskId;

        public SnapshotRecord(int i, ShellExecutor shellExecutor, int i2, StartingWindowRecordManager startingWindowRecordManager) {
            StartingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0 startingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0 = new StartingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0();
            startingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mScheduledRunnable = startingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0;
            this.mActivityType = i;
            this.mRemoveExecutor = shellExecutor;
            this.mTaskId = i2;
            this.mRecordManager = startingWindowRecordManager;
        }

        public abstract boolean hasImeSurface();

        @Override // com.android.wm.shell.startingsurface.StartingSurfaceDrawer.StartingWindowRecord
        public final boolean removeIfPossible(StartingWindowRemovalInfo startingWindowRemovalInfo, boolean z) {
            int i;
            if (z || this.mActivityType == 2 || (i = startingWindowRemovalInfo.deferRemoveMode) == 3 || this.mImeWindowDrawn) {
                removeImmediately();
                return true;
            }
            HandlerExecutor handlerExecutor = (HandlerExecutor) this.mRemoveExecutor;
            StartingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0 startingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0 = this.mScheduledRunnable;
            handlerExecutor.removeCallbacks(startingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0);
            long j = i != 1 ? i != 2 ? 100L : 3000L : 600L;
            handlerExecutor.executeDelayed(startingSurfaceDrawer$SnapshotRecord$$ExternalSyntheticLambda0, j);
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 7226291696181264257L, 1, Long.valueOf(j));
            }
            return false;
        }

        public void removeImmediately() {
            ((HandlerExecutor) this.mRemoveExecutor).removeCallbacks(this.mScheduledRunnable);
            StartingWindowRecordManager startingWindowRecordManager = this.mRecordManager;
            SparseArray sparseArray = startingWindowRecordManager.mStartingWindowRecords;
            int i = this.mTaskId;
            if (((StartingWindowRecord) sparseArray.get(i)) == this) {
                startingWindowRecordManager.mStartingWindowRecords.remove(i);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class StartingWindowRecord {
        public int mBGColor;

        public abstract boolean removeIfPossible(StartingWindowRemovalInfo startingWindowRemovalInfo, boolean z);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StartingWindowRecordManager {
        public final StartingWindowRemovalInfo mTmpRemovalInfo = new StartingWindowRemovalInfo();
        public final SparseArray mStartingWindowRecords = new SparseArray();

        public final void addRecord(int i, StartingWindowRecord startingWindowRecord) {
            StartingWindowRecord startingWindowRecord2 = (StartingWindowRecord) this.mStartingWindowRecords.get(i);
            if (startingWindowRecord2 != null) {
                StartingWindowRemovalInfo startingWindowRemovalInfo = this.mTmpRemovalInfo;
                startingWindowRemovalInfo.taskId = i;
                startingWindowRecord2.removeIfPossible(startingWindowRemovalInfo, true);
            }
            this.mStartingWindowRecords.put(i, startingWindowRecord);
        }

        public final void clearAllWindows() {
            int size = this.mStartingWindowRecords.size();
            int[] iArr = new int[size];
            int i = size - 1;
            for (int i2 = i; i2 >= 0; i2--) {
                iArr[i2] = this.mStartingWindowRecords.keyAt(i2);
            }
            while (i >= 0) {
                int i3 = iArr[i];
                StartingWindowRemovalInfo startingWindowRemovalInfo = this.mTmpRemovalInfo;
                startingWindowRemovalInfo.taskId = i3;
                removeWindow(startingWindowRemovalInfo, true);
                i--;
            }
        }

        public final StartingWindowRecord getRecord(int i) {
            return (StartingWindowRecord) this.mStartingWindowRecords.get(i);
        }

        public int recordSize() {
            return this.mStartingWindowRecords.size();
        }

        public final void removeWindow(StartingWindowRemovalInfo startingWindowRemovalInfo, boolean z) {
            int i = startingWindowRemovalInfo.taskId;
            StartingWindowRecord startingWindowRecord = (StartingWindowRecord) this.mStartingWindowRecords.get(i);
            if (startingWindowRecord == null || !startingWindowRecord.removeIfPossible(startingWindowRemovalInfo, z)) {
                return;
            }
            this.mStartingWindowRecords.remove(i);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WindowlessStartingWindow extends WindowlessWindowManager {
        public SurfaceControl mChildSurface;

        public final SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
            this.mChildSurface = new SurfaceControl.Builder().setContainerLayer().setName("Windowless window").setHidden(false).setParent(((WindowlessWindowManager) this).mRootSurface).setCallsite("WindowlessStartingWindow#attachToParentSurface").build();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            try {
                transaction.setLayer(this.mChildSurface, Integer.MAX_VALUE);
                transaction.apply();
                transaction.close();
                return this.mChildSurface;
            } catch (Throwable th) {
                try {
                    transaction.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static void onImeDrawnOnTask(StartingWindowRecordManager startingWindowRecordManager, int i) {
        StartingWindowRecord record = startingWindowRecordManager.getRecord(i);
        SnapshotRecord snapshotRecord = record instanceof SnapshotRecord ? (SnapshotRecord) record : null;
        if (snapshotRecord == null || !snapshotRecord.hasImeSurface()) {
            return;
        }
        snapshotRecord.mImeWindowDrawn = true;
        if (((HandlerExecutor) snapshotRecord.mRemoveExecutor).mHandler.hasCallbacks(snapshotRecord.mScheduledRunnable)) {
            snapshotRecord.removeImmediately();
        }
    }
}
