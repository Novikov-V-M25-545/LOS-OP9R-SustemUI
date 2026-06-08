package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.pip.PipTransitionState;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip1Module_ProvidePipTransitionStateFactory implements Provider {
    public static PipTransitionState providePipTransitionState() {
        PipTransitionState pipTransitionState = new PipTransitionState();
        pipTransitionState.mOnPipTransitionStateChangedListeners = new ArrayList();
        pipTransitionState.mState = 0;
        VarHandle.storeStoreFence();
        return pipTransitionState;
    }
}
