package com.android.wm.shell.dagger;

import android.content.pm.PackageManager;
import com.android.internal.logging.UiEventLogger;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvidePipUiEventLoggerFactory implements Provider {
    public static PipUiEventLogger providePipUiEventLogger(UiEventLogger uiEventLogger, PackageManager packageManager) {
        PipUiEventLogger pipUiEventLogger = new PipUiEventLogger();
        pipUiEventLogger.mUiEventLogger = uiEventLogger;
        pipUiEventLogger.mPackageManager = packageManager;
        pipUiEventLogger.mPackageUid = -1;
        VarHandle.storeStoreFence();
        return pipUiEventLogger;
    }
}
