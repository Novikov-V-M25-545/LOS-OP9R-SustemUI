package com.android.wm.shell.dagger;

import com.android.wm.shell.common.FloatingContentCoordinator;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideFloatingContentCoordinatorFactory implements Provider {
    public static FloatingContentCoordinator provideFloatingContentCoordinator() {
        FloatingContentCoordinator floatingContentCoordinator = new FloatingContentCoordinator();
        floatingContentCoordinator.allContentBounds = new HashMap();
        VarHandle.storeStoreFence();
        return floatingContentCoordinator;
    }
}
