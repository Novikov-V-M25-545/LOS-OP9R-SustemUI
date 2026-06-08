package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.desktopmode.education.AppToWebEducationFilter;
import com.android.wm.shell.desktopmode.education.data.AppToWebEducationDatastoreRepository;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideAppToWebEducationFilterFactory implements Provider {
    public static AppToWebEducationFilter provideAppToWebEducationFilter(Context context, AppToWebEducationDatastoreRepository appToWebEducationDatastoreRepository, AppToWebRepository appToWebRepository) {
        AppToWebEducationFilter appToWebEducationFilter = new AppToWebEducationFilter();
        appToWebEducationFilter.context = context;
        appToWebEducationFilter.appToWebEducationDatastoreRepository = appToWebEducationDatastoreRepository;
        appToWebEducationFilter.appToWebRepository = appToWebRepository;
        VarHandle.storeStoreFence();
        return appToWebEducationFilter;
    }
}
