package com.android.systemui.dagger;

import com.android.systemui.shared.system.DevicePolicyManagerWrapper;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SharedLibraryModule_ProvideDevicePolicyManagerWrapperFactory implements Provider {
    public static void provideDevicePolicyManagerWrapper(SharedLibraryModule sharedLibraryModule) {
        sharedLibraryModule.getClass();
        DevicePolicyManagerWrapper devicePolicyManagerWrapper = DevicePolicyManagerWrapper.sInstance;
    }
}
