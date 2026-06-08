package com.android.wm.shell.dagger;

import android.content.pm.PackageManager;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopUiEventLoggerFactory implements Provider {
    public static DesktopModeUiEventLogger provideDesktopUiEventLogger(UiEventLogger uiEventLogger, PackageManager packageManager) {
        DesktopModeUiEventLogger desktopModeUiEventLogger = new DesktopModeUiEventLogger();
        desktopModeUiEventLogger.uiEventLogger = uiEventLogger;
        desktopModeUiEventLogger.packageManager = packageManager;
        new InstanceIdSequence(Integer.MAX_VALUE);
        VarHandle.storeStoreFence();
        return desktopModeUiEventLogger;
    }
}
