package com.android.systemui.statusbar.policy.dagger;

import android.util.LruCache;
import com.android.settingslib.notification.modes.ZenIconLoader;
import com.google.common.util.concurrent.MoreExecutors;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarPolicyModule_ProvideZenIconLoaderFactory implements Provider {
    public static ZenIconLoader provideZenIconLoader(ExecutorService executorService) {
        ZenIconLoader zenIconLoader = new ZenIconLoader();
        zenIconLoader.mCache = new LruCache(50);
        zenIconLoader.mBackgroundExecutor = MoreExecutors.listeningDecorator(executorService);
        VarHandle.storeStoreFence();
        return zenIconLoader;
    }
}
