package com.android.wm.shell.startingsurface;

import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StartingWindowController$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StartingWindowController f$0;

    public /* synthetic */ StartingWindowController$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        StartingWindowController startingWindowController = this.f$0;
        switch (i) {
            case 0:
                startingWindowController.mShellTaskOrganizer.mStartingWindow = startingWindowController;
                ShellController shellController = startingWindowController.mShellController;
                StartingWindowController$$ExternalSyntheticLambda9 startingWindowController$$ExternalSyntheticLambda9 = new StartingWindowController$$ExternalSyntheticLambda9();
                startingWindowController$$ExternalSyntheticLambda9.f$0 = startingWindowController;
                VarHandle.storeStoreFence();
                shellController.addExternalInterface("com.android.wm.shell.startingsurface.IStartingWindow", startingWindowController$$ExternalSyntheticLambda9, startingWindowController);
                startingWindowController.mTransitions.registerObserver(startingWindowController.mRemoveStartingObserver);
                return;
            default:
                StartingSurfaceDrawer startingSurfaceDrawer = startingWindowController.mStartingSurfaceDrawer;
                startingSurfaceDrawer.getClass();
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
                    ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 5962205083984802852L, 0, null);
                }
                startingSurfaceDrawer.mWindowRecords.clearAllWindows();
                startingSurfaceDrawer.mWindowlessRecords.clearAllWindows();
                synchronized (startingWindowController.mTaskBackgroundColors) {
                    startingWindowController.mTaskBackgroundColors.clear();
                    break;
                }
                return;
        }
    }
}
