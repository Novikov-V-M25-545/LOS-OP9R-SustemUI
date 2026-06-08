package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.internal.policy.FoldLockSettingsObserver;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideFoldLockSettingsObserverFactory implements Provider {
    public static FoldLockSettingsObserver provideFoldLockSettingsObserver(Context context, Handler handler) {
        FoldLockSettingsObserver foldLockSettingsObserver = new FoldLockSettingsObserver(handler, context);
        foldLockSettingsObserver.register();
        return foldLockSettingsObserver;
    }
}
