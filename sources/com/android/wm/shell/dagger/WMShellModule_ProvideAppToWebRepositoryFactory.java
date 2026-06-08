package com.android.wm.shell.dagger;

import android.window.DesktopExperienceFlags;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl;
import dagger.internal.Provider;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideAppToWebRepositoryFactory implements Provider {
    public static AppToWebRepository provideAppToWebRepository(AppToWebRepositoryImpl appToWebRepositoryImpl, Optional optional) {
        AppToWebRepository appToWebRepository = appToWebRepositoryImpl;
        if (!DesktopExperienceFlags.ENABLE_WINDOW_DECORATION_REFACTOR.isTrue()) {
            appToWebRepository = appToWebRepositoryImpl;
            if (!optional.isEmpty()) {
                appToWebRepository = (AppToWebRepository) optional.get();
            }
        }
        appToWebRepository.getClass();
        return appToWebRepository;
    }
}
