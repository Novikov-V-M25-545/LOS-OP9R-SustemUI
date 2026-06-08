package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.CloseDesktopTaskTransitionHandler;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideCloseDesktopTaskTransitionHandlerFactory implements Provider {
    public static CloseDesktopTaskTransitionHandler provideCloseDesktopTaskTransitionHandler(Context context, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, Handler handler) {
        CloseDesktopTaskTransitionHandler.AnonymousClass1 anonymousClass1 = CloseDesktopTaskTransitionHandler.AnonymousClass1.INSTANCE;
        CloseDesktopTaskTransitionHandler closeDesktopTaskTransitionHandler = new CloseDesktopTaskTransitionHandler();
        closeDesktopTaskTransitionHandler.context = context;
        closeDesktopTaskTransitionHandler.mainExecutor = shellExecutor;
        closeDesktopTaskTransitionHandler.animExecutor = shellExecutor2;
        closeDesktopTaskTransitionHandler.transactionSupplier = anonymousClass1;
        closeDesktopTaskTransitionHandler.animHandler = handler;
        closeDesktopTaskTransitionHandler.runningAnimations = new LinkedHashMap();
        closeDesktopTaskTransitionHandler.interactionJankMonitor = InteractionJankMonitor.getInstance();
        VarHandle.storeStoreFence();
        return closeDesktopTaskTransitionHandler;
    }
}
