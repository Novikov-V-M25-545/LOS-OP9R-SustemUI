package com.android.systemui.shade;

import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeModule_Companion_ProvideShadeLockscreenInteractorFactory implements Provider {
    public static ShadeLockscreenInteractor provideShadeLockscreenInteractor(Provider provider) {
        Object obj = provider.get();
        obj.getClass();
        return (ShadeLockscreenInteractor) obj;
    }
}
