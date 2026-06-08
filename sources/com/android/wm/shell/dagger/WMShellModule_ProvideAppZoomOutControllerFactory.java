package com.android.wm.shell.dagger;

import android.content.Context;
import android.util.ArrayMap;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.appzoomout.AppZoomOutController;
import com.android.wm.shell.appzoomout.AppZoomOutDisplayAreaOrganizer;
import com.android.wm.shell.appzoomout.TopLevelZoomOutDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideAppZoomOutControllerFactory implements Provider {
    public static AppZoomOutController provideAppZoomOutController(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, DisplayLayout displayLayout, ShellExecutor shellExecutor, InteractionJankMonitor interactionJankMonitor) {
        AppZoomOutDisplayAreaOrganizer appZoomOutDisplayAreaOrganizer = new AppZoomOutDisplayAreaOrganizer(shellExecutor);
        DisplayLayout displayLayout2 = new DisplayLayout();
        appZoomOutDisplayAreaOrganizer.mDisplayLayout = displayLayout2;
        appZoomOutDisplayAreaOrganizer.mDisplayAreaTokenMap = new ArrayMap();
        appZoomOutDisplayAreaOrganizer.mProgress = -1.0f;
        appZoomOutDisplayAreaOrganizer.mCornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(context);
        displayLayout2.set(displayLayout);
        VarHandle.storeStoreFence();
        TopLevelZoomOutDisplayAreaOrganizer topLevelZoomOutDisplayAreaOrganizer = new TopLevelZoomOutDisplayAreaOrganizer(shellExecutor);
        topLevelZoomOutDisplayAreaOrganizer.context = context;
        topLevelZoomOutDisplayAreaOrganizer.interactionJankMonitor = interactionJankMonitor;
        topLevelZoomOutDisplayAreaOrganizer.mDisplayAreaTokenMap = new ArrayMap();
        DisplayLayout displayLayout3 = new DisplayLayout();
        topLevelZoomOutDisplayAreaOrganizer.mDisplayLayout = displayLayout3;
        topLevelZoomOutDisplayAreaOrganizer.cornerRadius = 1.0f;
        displayLayout3.set(displayLayout);
        topLevelZoomOutDisplayAreaOrganizer.cornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(context);
        VarHandle.storeStoreFence();
        return new AppZoomOutController(context, shellInit, shellTaskOrganizer, displayController, appZoomOutDisplayAreaOrganizer, topLevelZoomOutDisplayAreaOrganizer, shellExecutor);
    }
}
