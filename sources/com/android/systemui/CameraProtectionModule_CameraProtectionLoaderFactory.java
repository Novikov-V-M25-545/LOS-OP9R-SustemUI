package com.android.systemui;

import android.content.Context;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CameraProtectionModule_CameraProtectionLoaderFactory implements Provider {
    public static CameraProtectionLoaderImpl cameraProtectionLoader(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass186 anonymousClass186, Context context) {
        return anonymousClass186.create(context);
    }
}
