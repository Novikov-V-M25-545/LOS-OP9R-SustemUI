package com.android.systemui.dagger;

import com.android.systemui.shared.system.ActivityManagerWrapper;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SharedLibraryModule_ProvideActivityManagerWrapperFactory implements Provider {
    public static ActivityManagerWrapper provideActivityManagerWrapper(SharedLibraryModule sharedLibraryModule) {
        sharedLibraryModule.getClass();
        ActivityManagerWrapper activityManagerWrapper = ActivityManagerWrapper.sInstance;
        activityManagerWrapper.getClass();
        return activityManagerWrapper;
    }
}
