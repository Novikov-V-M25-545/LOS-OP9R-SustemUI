package com.android.wm.shell.dagger;

import android.util.SparseArray;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.fullscreen.FullscreenTaskListener;
import com.android.wm.shell.fullscreen.FullscreenTaskListener$$ExternalSyntheticLambda0;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideFullscreenTaskListenerFactory implements Provider {
    public static FullscreenTaskListener provideFullscreenTaskListener(Optional optional, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Optional optional2, Optional optional3) {
        FullscreenTaskListener fullscreenTaskListener;
        if (optional.isPresent()) {
            fullscreenTaskListener = (FullscreenTaskListener) optional.get();
        } else {
            fullscreenTaskListener = new FullscreenTaskListener();
            fullscreenTaskListener.mTasks = new SparseArray();
            fullscreenTaskListener.mShellTaskOrganizer = shellTaskOrganizer;
            fullscreenTaskListener.mWindowDecorViewModelOptional = optional2;
            fullscreenTaskListener.mDesktopWallpaperActivityTokenProviderOptional = optional3;
            if (shellInit != null) {
                FullscreenTaskListener$$ExternalSyntheticLambda0 fullscreenTaskListener$$ExternalSyntheticLambda0 = new FullscreenTaskListener$$ExternalSyntheticLambda0();
                fullscreenTaskListener$$ExternalSyntheticLambda0.f$0 = fullscreenTaskListener;
                VarHandle.storeStoreFence();
                shellInit.addInitCallback(fullscreenTaskListener$$ExternalSyntheticLambda0, fullscreenTaskListener);
            }
            VarHandle.storeStoreFence();
        }
        fullscreenTaskListener.getClass();
        return fullscreenTaskListener;
    }
}
