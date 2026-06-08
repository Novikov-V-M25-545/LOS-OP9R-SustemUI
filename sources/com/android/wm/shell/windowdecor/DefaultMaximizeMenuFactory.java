package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultMaximizeMenuFactory {
    public static final DefaultMaximizeMenuFactory INSTANCE = new DefaultMaximizeMenuFactory();

    public static MaximizeMenu create(SyncTransactionQueue syncTransactionQueue, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController, WindowDecorationActions windowDecorationActions, ActivityManager.RunningTaskInfo runningTaskInfo, Context context, Function2 function2, Supplier supplier, DesktopModeUiEventLogger desktopModeUiEventLogger) {
        MaximizeMenu maximizeMenu = new MaximizeMenu();
        maximizeMenu.syncQueue = syncTransactionQueue;
        maximizeMenu.rootTdaOrganizer = rootTaskDisplayAreaOrganizer;
        maximizeMenu.displayController = displayController;
        maximizeMenu.windowDecorationActions = windowDecorationActions;
        maximizeMenu.taskInfo = runningTaskInfo;
        maximizeMenu.decorWindowContext = context;
        maximizeMenu.positionSupplier = function2;
        maximizeMenu.transactionSupplier = supplier;
        maximizeMenu.desktopModeUiEventLogger = desktopModeUiEventLogger;
        maximizeMenu.cornerRadius = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_maximize_menu_corner_radius);
        maximizeMenu.menuPadding = context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_menu_padding);
        VarHandle.storeStoreFence();
        return maximizeMenu;
    }
}
