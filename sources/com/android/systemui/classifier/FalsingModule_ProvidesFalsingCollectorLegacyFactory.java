package com.android.systemui.classifier;

import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FalsingModule_ProvidesFalsingCollectorLegacyFactory implements Provider {
    public static FalsingCollectorImpl providesFalsingCollectorLegacy(Object obj) {
        FalsingCollectorImpl falsingCollectorImpl = (FalsingCollectorImpl) obj;
        falsingCollectorImpl.getClass();
        return falsingCollectorImpl;
    }
}
