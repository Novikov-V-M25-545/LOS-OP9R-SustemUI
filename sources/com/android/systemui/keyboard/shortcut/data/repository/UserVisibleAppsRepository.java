package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.pm.LauncherApps;
import android.os.Handler;
import com.android.systemui.settings.UserTracker;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UserVisibleAppsRepository {
    public final Executor bgExecutor;
    public final Handler bgHandler;
    public final LauncherApps launcherApps;
    public final UserTracker userTracker;

    public UserVisibleAppsRepository(UserTracker userTracker, Executor executor, Handler handler, LauncherApps launcherApps) {
        this.userTracker = userTracker;
        this.bgExecutor = executor;
        this.bgHandler = handler;
        this.launcherApps = launcherApps;
    }
}
