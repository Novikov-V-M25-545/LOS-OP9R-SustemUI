package com.android.wm.shell.desktopmode;

import android.window.RemoteTransition;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$IDesktopModeImpl$moveToDesktop$1 implements Consumer {
    public /* synthetic */ IMoveToDesktopCallback $callback;
    public /* synthetic */ RemoteTransition $remoteTransition;
    public /* synthetic */ int $taskId;
    public /* synthetic */ DesktopModeTransitionSource $transitionSource;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DesktopTasksController.moveTaskToDefaultDeskAndActivate$default((DesktopTasksController) obj, this.$taskId, this.$transitionSource, this.$remoteTransition, this.$callback, 2);
    }
}
