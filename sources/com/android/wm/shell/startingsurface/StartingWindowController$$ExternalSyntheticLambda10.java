package com.android.wm.shell.startingsurface;

import android.window.StartingWindowRemovalInfo;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StartingWindowController$$ExternalSyntheticLambda10 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StartingWindowController f$0;
    public /* synthetic */ StartingWindowRemovalInfo f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StartingWindowController startingWindowController = this.f$0;
                StartingWindowRemovalInfo startingWindowRemovalInfo = this.f$1;
                StartingSurfaceDrawer startingSurfaceDrawer = startingWindowController.mStartingSurfaceDrawer;
                startingSurfaceDrawer.getClass();
                if (startingWindowRemovalInfo.windowlessSurface) {
                    startingSurfaceDrawer.mWindowlessRecords.removeWindow(startingWindowRemovalInfo, startingWindowRemovalInfo.removeImmediately);
                    return;
                }
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 4806354277159419601L, 1, Long.valueOf(startingWindowRemovalInfo.taskId));
                }
                startingSurfaceDrawer.mWindowRecords.removeWindow(startingWindowRemovalInfo, startingWindowRemovalInfo.removeImmediately);
                return;
            default:
                StartingWindowController startingWindowController2 = this.f$0;
                StartingWindowRemovalInfo startingWindowRemovalInfo2 = this.f$1;
                synchronized (startingWindowController2.mTaskBackgroundColors) {
                    startingWindowController2.mTaskBackgroundColors.delete(startingWindowRemovalInfo2.taskId);
                    break;
                }
                return;
        }
    }
}
