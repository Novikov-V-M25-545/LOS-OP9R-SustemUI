package com.android.systemui.dagger;

import dagger.internal.Provider;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommonSystemUIUnfoldModule_Companion_SysUiUnfoldComponentFactory implements Provider {
    public static Optional sysUiUnfoldComponent(Optional optional) {
        Optional optional2 = (Optional) (optional.isPresent() ? optional.get() : Optional.empty());
        optional2.getClass();
        return optional2;
    }
}
