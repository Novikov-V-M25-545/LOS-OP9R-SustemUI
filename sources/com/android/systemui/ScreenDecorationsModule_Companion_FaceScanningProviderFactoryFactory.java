package com.android.systemui;

import android.content.Context;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.decor.FaceScanningProviderFactoryImpl;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ScreenDecorationsModule_Companion_FaceScanningProviderFactoryFactory implements Provider {
    public static FaceScanningProviderFactoryImpl faceScanningProviderFactory(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass185 anonymousClass185, Context context) {
        return anonymousClass185.create(context);
    }
}
