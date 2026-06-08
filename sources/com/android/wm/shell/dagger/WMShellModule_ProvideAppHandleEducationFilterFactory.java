package com.android.wm.shell.dagger;

import android.app.usage.UsageStatsManager;
import android.content.Context;
import com.android.wm.shell.desktopmode.education.AppHandleEducationFilter;
import com.android.wm.shell.desktopmode.education.data.AppHandleEducationDatastoreRepository;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideAppHandleEducationFilterFactory implements Provider {
    public static AppHandleEducationFilter provideAppHandleEducationFilter(Context context, AppHandleEducationDatastoreRepository appHandleEducationDatastoreRepository) {
        AppHandleEducationFilter appHandleEducationFilter = new AppHandleEducationFilter();
        appHandleEducationFilter.context = context;
        appHandleEducationFilter.appHandleEducationDatastoreRepository = appHandleEducationDatastoreRepository;
        appHandleEducationFilter.usageStatsManager = (UsageStatsManager) context.getSystemService("usagestats");
        VarHandle.storeStoreFence();
        return appHandleEducationFilter;
    }
}
