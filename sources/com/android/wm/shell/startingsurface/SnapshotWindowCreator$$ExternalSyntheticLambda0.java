package com.android.wm.shell.startingsurface;

import android.window.StartingWindowRemovalInfo;
import com.android.wm.shell.startingsurface.StartingSurfaceDrawer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SnapshotWindowCreator$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SnapshotWindowCreator f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SnapshotWindowCreator snapshotWindowCreator = this.f$0;
        int i = this.f$1;
        StartingSurfaceDrawer.StartingWindowRecordManager startingWindowRecordManager = snapshotWindowCreator.mStartingWindowRecordManager;
        StartingWindowRemovalInfo startingWindowRemovalInfo = startingWindowRecordManager.mTmpRemovalInfo;
        startingWindowRemovalInfo.taskId = i;
        startingWindowRecordManager.removeWindow(startingWindowRemovalInfo, true);
    }
}
