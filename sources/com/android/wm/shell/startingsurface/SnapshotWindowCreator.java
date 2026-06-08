package com.android.wm.shell.startingsurface;

import android.os.RemoteException;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.startingsurface.StartingSurfaceDrawer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SnapshotWindowCreator {
    public ShellExecutor mMainExecutor;
    public StartingSurfaceDrawer.StartingWindowRecordManager mStartingWindowRecordManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SnapshotWindowRecord extends StartingSurfaceDrawer.SnapshotRecord {
        public TaskSnapshotWindow mTaskSnapshotWindow;

        @Override // com.android.wm.shell.startingsurface.StartingSurfaceDrawer.SnapshotRecord
        public final boolean hasImeSurface() {
            return this.mTaskSnapshotWindow.mHasImeSurface;
        }

        @Override // com.android.wm.shell.startingsurface.StartingSurfaceDrawer.SnapshotRecord
        public final void removeImmediately() {
            super.removeImmediately();
            TaskSnapshotWindow taskSnapshotWindow = this.mTaskSnapshotWindow;
            taskSnapshotWindow.getClass();
            try {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, -2148041522326587115L, 3, Boolean.valueOf(taskSnapshotWindow.mHasDrawn));
                }
                taskSnapshotWindow.mSession.remove(taskSnapshotWindow.mWindow.asBinder());
            } catch (RemoteException unused) {
            }
        }
    }
}
