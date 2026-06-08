package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopPersistentRepositoryFactory implements Provider {
    public static DesktopPersistentRepository provideDesktopPersistentRepository(Context context, CoroutineScope coroutineScope) {
        return new DesktopPersistentRepository(context, coroutineScope);
    }
}
