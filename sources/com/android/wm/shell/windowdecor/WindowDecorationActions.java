package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Intent;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$InputMethod;
import com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface WindowDecorationActions {
    void onLeftSnap(int i, DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod);

    void onMaximizeOrRestore(int i, ToggleTaskSizeInteraction.AmbiguousSource ambiguousSource, DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod);

    void onOpenInBrowser(Intent intent, int i);

    void onOpenInstance(ActivityManager.RunningTaskInfo runningTaskInfo, int i);

    void onRightSnap(int i, DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod);
}
