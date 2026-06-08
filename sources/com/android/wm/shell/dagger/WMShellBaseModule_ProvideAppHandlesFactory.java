package com.android.wm.shell.dagger;

import dagger.internal.Provider;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideAppHandlesFactory implements Provider {
    public static Optional provideAppHandles(Optional optional) {
        Optional map = optional.map(new WMShellBaseModule$$ExternalSyntheticLambda0(5));
        map.getClass();
        return map;
    }
}
