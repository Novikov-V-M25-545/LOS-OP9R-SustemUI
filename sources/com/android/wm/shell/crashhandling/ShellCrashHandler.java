package com.android.wm.shell.crashhandling;

import android.app.ActivityManager;
import android.window.DesktopExperienceFlags;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.HomeIntentProvider;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShellCrashHandler {
    public DesktopState desktopState;
    public HomeIntentProvider homeIntentProvider;
    public ShellTaskOrganizer shellTaskOrganizer;

    /* JADX INFO: renamed from: com.android.wm.shell.crashhandling.ShellCrashHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ ShellCrashHandler $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            ShellCrashHandler shellCrashHandler = this.$tmp0;
            ShellTaskOrganizer shellTaskOrganizer = shellCrashHandler.shellTaskOrganizer;
            if (!shellCrashHandler.desktopState.canEnterDesktopMode() || DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                return;
            }
            ArrayList runningTasks = shellTaskOrganizer.getRunningTasks();
            int size = runningTasks.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj = runningTasks.get(i);
                i++;
                if (((ActivityManager.RunningTaskInfo) obj).getWindowingMode() == 5) {
                    z = true;
                }
                if (z) {
                    WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                    shellCrashHandler.homeIntentProvider.addLaunchHomePendingIntent(windowContainerTransaction, 0, null);
                    shellTaskOrganizer.applyTransaction(windowContainerTransaction);
                    return;
                }
            }
        }
    }
}
