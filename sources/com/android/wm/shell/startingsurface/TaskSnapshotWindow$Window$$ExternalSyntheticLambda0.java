package com.android.wm.shell.startingsurface;

import android.util.MergedConfiguration;
import android.view.ViewRootImpl;
import android.view.WindowRelayoutResult;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TaskSnapshotWindow$Window$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ WindowRelayoutResult f$0;
    public /* synthetic */ TaskSnapshotWindow f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        WindowRelayoutResult windowRelayoutResult = this.f$0;
        TaskSnapshotWindow taskSnapshotWindow = this.f$1;
        boolean z = this.f$2;
        MergedConfiguration mergedConfiguration = windowRelayoutResult.mergedConfiguration;
        boolean z2 = (mergedConfiguration == null || taskSnapshotWindow.mOrientationOnCreation == mergedConfiguration.getMergedConfiguration().orientation) ? false : true;
        if (z2) {
            taskSnapshotWindow.clearWindowSynced();
        } else if (!ViewRootImpl.NoPreloadHolder.sAlwaysSeqId && z && taskSnapshotWindow.mHasDrawn) {
            taskSnapshotWindow.reportDrawn();
        }
        if (!ViewRootImpl.NoPreloadHolder.sAlwaysSeqId || (i = windowRelayoutResult.syncSeqId) <= taskSnapshotWindow.mSeqId) {
            return;
        }
        taskSnapshotWindow.mSeqId = i;
        if (taskSnapshotWindow.mHasDrawn || z2) {
            taskSnapshotWindow.reportDrawn();
        }
    }
}
