package com.android.wm.shell.windowdecor.viewholder;

import android.util.Log;
import com.android.systemui.statusbar.layout.ui.viewmodel.AppHandlesViewModel$_appHandleBounds$1$listener$1;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleNotifier$AppHandlesImpl$addListener$1 implements Runnable {
    public /* synthetic */ AppHandlesViewModel$_appHandleBounds$1$listener$1 $listener;
    public /* synthetic */ Executor $sysuiExecutor;
    public /* synthetic */ AppHandleNotifier this$0;

    @Override // java.lang.Runnable
    public final void run() {
        AppHandleNotifier appHandleNotifier = this.this$0;
        Executor executor = this.$sysuiExecutor;
        AppHandlesViewModel$_appHandleBounds$1$listener$1 appHandlesViewModel$_appHandleBounds$1$listener$1 = this.$listener;
        appHandleNotifier.listeners.put(appHandlesViewModel$_appHandleBounds$1$listener$1, executor);
        Map map = MapsKt.toMap(appHandleNotifier.currentHandles);
        try {
            AppHandleNotifier$addListener$1 appHandleNotifier$addListener$1 = new AppHandleNotifier$addListener$1(0);
            appHandleNotifier$addListener$1.$listener = appHandlesViewModel$_appHandleBounds$1$listener$1;
            appHandleNotifier$addListener$1.$handlesToNotify = map;
            VarHandle.storeStoreFence();
            executor.execute(appHandleNotifier$addListener$1);
        } catch (Exception e) {
            Log.e(appHandleNotifier.TAG, "Failed to execute initial notification for listener on " + executor, e);
        }
    }
}
