package com.android.wm.shell.recents;

import android.app.ActivityTaskManager;
import android.os.RemoteException;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.sysui.ShellCommandHandler;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecentsShellCommandHandler implements ShellCommandHandler.ShellCommandActionHandler {
    public RecentTasksController recentTasksController;

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public final boolean onShellCommand(PrintWriter printWriter, String[] strArr) {
        if (!Intrinsics.areEqual(strArr[0], "clearAll")) {
            FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "Invalid command: ", strArr[0]);
            return false;
        }
        try {
            this.recentTasksController.getClass();
            ActivityTaskManager.getService().removeAllVisibleRecentTasks();
            return true;
        } catch (RemoteException e) {
            printWriter.println("Exception while removing visible recent tasks:");
            e.printStackTrace(printWriter);
            return false;
        }
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public final void printShellCommandHelp(String str, PrintWriter printWriter) {
        printWriter.println("    clearAll");
        printWriter.println("      Clears all visible recent tasks.");
    }
}
