package com.android.wm.shell.dagger;

import android.app.ActivityTaskManager;
import android.os.Handler;
import com.android.wm.shell.common.TaskStackListenerImpl;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProviderTaskStackListenerImplFactory implements Provider {
    public static TaskStackListenerImpl providerTaskStackListenerImpl(Handler handler) {
        TaskStackListenerImpl taskStackListenerImpl = new TaskStackListenerImpl();
        taskStackListenerImpl.mTaskStackListeners = new ArrayList();
        taskStackListenerImpl.mTmpListeners = new ArrayList();
        taskStackListenerImpl.mActivityTaskManager = ActivityTaskManager.getService();
        taskStackListenerImpl.mMainHandler = new Handler(handler.getLooper(), taskStackListenerImpl);
        VarHandle.storeStoreFence();
        return taskStackListenerImpl;
    }
}
