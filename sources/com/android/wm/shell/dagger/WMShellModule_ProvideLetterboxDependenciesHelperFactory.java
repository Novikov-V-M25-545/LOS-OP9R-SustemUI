package com.android.wm.shell.dagger;

import com.android.wm.shell.compatui.letterbox.config.DefaultLetterboxDependenciesHelper;
import com.android.wm.shell.compatui.letterbox.config.IgnoreLetterboxDependenciesHelper;
import com.android.wm.shell.compatui.letterbox.config.LetterboxDependenciesHelper;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideLetterboxDependenciesHelperFactory implements Provider {
    public static LetterboxDependenciesHelper provideLetterboxDependenciesHelper(DesktopState desktopState, Optional optional) {
        if (!desktopState.canEnterDesktopMode()) {
            return new IgnoreLetterboxDependenciesHelper();
        }
        DesktopRepository current = ((DesktopUserRepositories) optional.get()).getCurrent();
        DefaultLetterboxDependenciesHelper defaultLetterboxDependenciesHelper = new DefaultLetterboxDependenciesHelper();
        defaultLetterboxDependenciesHelper.desktopRepository = current;
        VarHandle.storeStoreFence();
        return defaultLetterboxDependenciesHelper;
    }
}
