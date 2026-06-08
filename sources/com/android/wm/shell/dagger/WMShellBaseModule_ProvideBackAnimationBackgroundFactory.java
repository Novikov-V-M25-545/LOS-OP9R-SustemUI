package com.android.wm.shell.dagger;

import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.back.BackAnimationBackground;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideBackAnimationBackgroundFactory implements Provider {
    public static BackAnimationBackground provideBackAnimationBackground(RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        BackAnimationBackground backAnimationBackground = new BackAnimationBackground();
        backAnimationBackground.mRootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        VarHandle.storeStoreFence();
        return backAnimationBackground;
    }
}
