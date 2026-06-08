package com.android.systemui.dagger;

import com.android.systemui.minmode.MinModeManagerImpl;
import dagger.internal.Provider;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ReferenceSystemUIModule_BindMinModeManagerFactory implements Provider {
    public static Optional bindMinModeManager(Provider provider) {
        Optional optionalOf = Optional.of((MinModeManagerImpl) provider.get());
        optionalOf.getClass();
        return optionalOf;
    }
}
