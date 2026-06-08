package com.android.wm.shell.dagger;

import android.util.ArraySet;
import android.util.SparseArray;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.FocusTransitionObserver$$ExternalSyntheticLambda0;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideFocusTransitionObserverFactory implements Provider {
    public static FocusTransitionObserver provideFocusTransitionObserver(ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
        FocusTransitionObserver focusTransitionObserver = new FocusTransitionObserver();
        focusTransitionObserver.mLocalListeners = new HashMap();
        focusTransitionObserver.mFocusedDisplayId = 0;
        focusTransitionObserver.mFocusedTaskOnDisplay = new SparseArray();
        focusTransitionObserver.mTmpTasksToBeNotified = new ArraySet();
        focusTransitionObserver.mShellCommandHandler = shellCommandHandler;
        FocusTransitionObserver$$ExternalSyntheticLambda0 focusTransitionObserver$$ExternalSyntheticLambda0 = new FocusTransitionObserver$$ExternalSyntheticLambda0();
        focusTransitionObserver$$ExternalSyntheticLambda0.f$0 = focusTransitionObserver;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(focusTransitionObserver$$ExternalSyntheticLambda0, focusTransitionObserver);
        VarHandle.storeStoreFence();
        return focusTransitionObserver;
    }
}
