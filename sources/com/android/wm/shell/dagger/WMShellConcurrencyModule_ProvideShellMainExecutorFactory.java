package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.wm.shell.R;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellConcurrencyModule_ProvideShellMainExecutorFactory implements Provider {
    public static ShellExecutor provideShellMainExecutor(Context context, Handler handler, ShellExecutor shellExecutor) {
        if (context.getResources().getBoolean(R.bool.config_enableShellMainThread)) {
            shellExecutor = new HandlerExecutor(handler, 0);
        }
        shellExecutor.getClass();
        return shellExecutor;
    }
}
