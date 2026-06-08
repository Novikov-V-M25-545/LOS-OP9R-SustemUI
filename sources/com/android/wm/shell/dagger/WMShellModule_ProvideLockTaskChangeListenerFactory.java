package com.android.wm.shell.dagger;

import com.android.wm.shell.common.LockTaskChangeListener;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideLockTaskChangeListenerFactory implements Provider {
    public static LockTaskChangeListener provideLockTaskChangeListener(ShellInit shellInit, TaskStackListenerImpl taskStackListenerImpl) {
        LockTaskChangeListener lockTaskChangeListener = new LockTaskChangeListener();
        lockTaskChangeListener.taskStackListenerImpl = taskStackListenerImpl;
        lockTaskChangeListener.listeners = new LinkedHashSet();
        LockTaskChangeListener.AnonymousClass1 anonymousClass1 = new LockTaskChangeListener.AnonymousClass1();
        anonymousClass1.$tmp0 = lockTaskChangeListener;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, lockTaskChangeListener);
        VarHandle.storeStoreFence();
        return lockTaskChangeListener;
    }
}
