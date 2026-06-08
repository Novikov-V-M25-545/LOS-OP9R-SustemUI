package com.android.wm.shell.dagger;

import com.android.wm.shell.common.split.SplitState;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.HashSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideSplitStateFactory implements Provider {
    public static SplitState provideSplitState() {
        SplitState splitState = new SplitState();
        splitState.mState = -1;
        splitState.mListeners = new HashSet();
        VarHandle.storeStoreFence();
        return splitState;
    }
}
