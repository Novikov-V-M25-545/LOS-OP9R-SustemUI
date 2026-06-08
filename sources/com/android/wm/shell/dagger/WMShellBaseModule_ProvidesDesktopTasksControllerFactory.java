package com.android.wm.shell.dagger;

import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvidesDesktopTasksControllerFactory implements Provider {
    public static Optional providesDesktopTasksController(DesktopState desktopState, Optional optional) {
        WMShellBaseModule$$ExternalSyntheticLambda6 wMShellBaseModule$$ExternalSyntheticLambda6 = new WMShellBaseModule$$ExternalSyntheticLambda6(0);
        wMShellBaseModule$$ExternalSyntheticLambda6.f$0 = desktopState;
        VarHandle.storeStoreFence();
        Optional optionalFlatMap = optional.flatMap(wMShellBaseModule$$ExternalSyntheticLambda6);
        optionalFlatMap.getClass();
        return optionalFlatMap;
    }
}
