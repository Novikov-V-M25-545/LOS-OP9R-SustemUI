package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.HomeTransitionObserver;
import com.android.wm.shell.transition.HomeTransitionObserver$$ExternalSyntheticLambda0;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideHomeTransitionObserverFactory implements Provider {
    public static HomeTransitionObserver provideHomeTransitionObserver(Context context, ShellExecutor shellExecutor, DisplayInsetsController displayInsetsController, ShellInit shellInit) {
        HomeTransitionObserver homeTransitionObserver = new HomeTransitionObserver();
        homeTransitionObserver.mListenerUserId = -10000;
        homeTransitionObserver.mIsHomeVisibleForUser = new HashMap();
        homeTransitionObserver.mContext = context;
        homeTransitionObserver.mMainExecutor = shellExecutor;
        homeTransitionObserver.mDisplayInsetsController = displayInsetsController;
        HomeTransitionObserver$$ExternalSyntheticLambda0 homeTransitionObserver$$ExternalSyntheticLambda0 = new HomeTransitionObserver$$ExternalSyntheticLambda0();
        homeTransitionObserver$$ExternalSyntheticLambda0.f$0 = homeTransitionObserver;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(homeTransitionObserver$$ExternalSyntheticLambda0, homeTransitionObserver);
        VarHandle.storeStoreFence();
        return homeTransitionObserver;
    }
}
