package com.android.wm.shell.dagger;

import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideRemoteTransitionsFactory implements Provider {
    public static Transitions.ShellTransitionImpl provideRemoteTransitions(Transitions transitions) {
        Transitions.ShellTransitionImpl shellTransitionImpl = transitions.mImpl;
        shellTransitionImpl.getClass();
        return shellTransitionImpl;
    }
}
