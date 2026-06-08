package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import android.view.WindowManager;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.UiEventLogger;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideOneHandedControllerFactory implements Provider {
    public static OneHandedController provideOneHandedController(Context context, Handler handler, WindowManager windowManager, InteractionJankMonitor interactionJankMonitor, UiEventLogger uiEventLogger, DisplayController displayController, DisplayLayout displayLayout, ShellExecutor shellExecutor, TaskStackListenerImpl taskStackListenerImpl, ShellCommandHandler shellCommandHandler, ShellController shellController, ShellInit shellInit) {
        return OneHandedController.create(context, handler, windowManager, interactionJankMonitor, uiEventLogger, displayController, displayLayout, shellExecutor, taskStackListenerImpl, shellCommandHandler, shellController, shellInit);
    }
}
