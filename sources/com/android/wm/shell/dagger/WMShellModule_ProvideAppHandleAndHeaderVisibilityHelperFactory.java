package com.android.wm.shell.dagger;

import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.windowdecor.common.AppHandleAndHeaderVisibilityHelper;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideAppHandleAndHeaderVisibilityHelperFactory implements Provider {
    public static AppHandleAndHeaderVisibilityHelper provideAppHandleAndHeaderVisibilityHelper(DisplayController displayController, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState, Optional optional) {
        AppHandleAndHeaderVisibilityHelper appHandleAndHeaderVisibilityHelper = new AppHandleAndHeaderVisibilityHelper();
        appHandleAndHeaderVisibilityHelper.displayController = displayController;
        appHandleAndHeaderVisibilityHelper.desktopModeCompatPolicy = desktopModeCompatPolicy;
        appHandleAndHeaderVisibilityHelper.desktopState = desktopState;
        VarHandle.storeStoreFence();
        return appHandleAndHeaderVisibilityHelper;
    }
}
