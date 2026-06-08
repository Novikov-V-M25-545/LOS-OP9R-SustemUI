package com.android.systemui.statusbar.dagger;

import com.android.systemui.shade.ShadeSurface;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CentralSurfacesDependenciesModule_ProvideShadeSurfaceFactory implements Provider {
    public static ShadeSurface provideShadeSurface(Provider provider) {
        ShadeSurface shadeSurface = (ShadeSurface) provider.get();
        shadeSurface.getClass();
        return shadeSurface;
    }
}
