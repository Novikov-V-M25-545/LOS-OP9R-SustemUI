package com.android.wm.shell.dagger;

import com.android.wm.shell.freeform.FreeformTaskTransitionHandler;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarter;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarterInitializer;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideFreeformTaskTransitionStarterInitializerFactory implements Provider {
    public static FreeformTaskTransitionStarterInitializer provideFreeformTaskTransitionStarterInitializer(ShellInit shellInit, WindowDecorViewModel windowDecorViewModel, FreeformTaskTransitionHandler freeformTaskTransitionHandler, Optional optional) {
        FreeformTaskTransitionStarter freeformTaskTransitionStarter = freeformTaskTransitionHandler;
        if (optional.isPresent()) {
            freeformTaskTransitionStarter = (FreeformTaskTransitionStarter) optional.get();
        }
        FreeformTaskTransitionStarterInitializer freeformTaskTransitionStarterInitializer = new FreeformTaskTransitionStarterInitializer();
        freeformTaskTransitionStarterInitializer.windowDecorViewModel = windowDecorViewModel;
        freeformTaskTransitionStarterInitializer.freeformTaskTransitionStarter = freeformTaskTransitionStarter;
        FreeformTaskTransitionStarterInitializer.AnonymousClass1 anonymousClass1 = new FreeformTaskTransitionStarterInitializer.AnonymousClass1();
        anonymousClass1.$tmp0 = freeformTaskTransitionStarterInitializer;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, freeformTaskTransitionStarterInitializer);
        VarHandle.storeStoreFence();
        return freeformTaskTransitionStarterInitializer;
    }
}
