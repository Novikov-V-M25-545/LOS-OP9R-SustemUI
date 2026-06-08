package com.android.systemui.screenshot.appclips;

import android.content.pm.PackageManager;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.screenshot.appclips.AppClipsViewModel;
import com.android.systemui.settings.UserTracker;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AppClipsActivity_Factory implements Provider {
    public static AppClipsActivity newInstance(AppClipsViewModel.Factory factory, PackageManager packageManager, UserTracker userTracker, UiEventLogger uiEventLogger) {
        return new AppClipsActivity(factory, packageManager, userTracker, uiEventLogger);
    }
}
