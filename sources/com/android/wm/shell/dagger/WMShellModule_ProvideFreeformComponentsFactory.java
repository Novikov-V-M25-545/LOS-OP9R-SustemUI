package com.android.wm.shell.dagger;

import com.android.wm.shell.freeform.FreeformComponents;
import com.android.wm.shell.freeform.FreeformTaskTransitionHandler;
import com.android.wm.shell.freeform.FreeformTaskTransitionObserver;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarterInitializer;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideFreeformComponentsFactory implements Provider {
    public static FreeformComponents provideFreeformComponents(FreeformTaskTransitionHandler freeformTaskTransitionHandler, FreeformTaskTransitionObserver freeformTaskTransitionObserver, FreeformTaskTransitionStarterInitializer freeformTaskTransitionStarterInitializer) {
        Optional.of(freeformTaskTransitionHandler);
        Optional.of(freeformTaskTransitionObserver);
        Optional.of(freeformTaskTransitionStarterInitializer);
        FreeformComponents freeformComponents = new FreeformComponents();
        VarHandle.storeStoreFence();
        return freeformComponents;
    }
}
