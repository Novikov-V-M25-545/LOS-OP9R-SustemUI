package com.android.wm.shell.dagger;

import android.content.Context;
import android.util.SparseArray;
import com.android.wm.shell.common.UserProfileContexts;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideUserProfilesContextsFactory implements Provider {
    public static UserProfileContexts provideUserProfilesContexts(Context context, ShellController shellController, ShellInit shellInit) {
        UserProfileContexts userProfileContexts = new UserProfileContexts();
        userProfileContexts.baseContext = context;
        userProfileContexts.shellController = shellController;
        userProfileContexts.currentProfilesContext = new SparseArray();
        userProfileContexts.shellUserId = context.getUserId();
        UserProfileContexts.AnonymousClass1 anonymousClass1 = new UserProfileContexts.AnonymousClass1();
        anonymousClass1.$tmp0 = userProfileContexts;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, userProfileContexts);
        VarHandle.storeStoreFence();
        return userProfileContexts;
    }
}
