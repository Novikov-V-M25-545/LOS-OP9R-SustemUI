package com.android.wm.shell.dagger;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.windowdecor.viewholder.AppHandleNotifier;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideAppHandleNotifierFactory implements Provider {
    public static AppHandleNotifier provideAppHandleNotifier(ShellExecutor shellExecutor, WindowDecorCaptionRepository windowDecorCaptionRepository, CoroutineScope coroutineScope) {
        return new AppHandleNotifier(shellExecutor, windowDecorCaptionRepository, coroutineScope);
    }
}
