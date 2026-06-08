package com.android.systemui.statusbar.notification.row.icon;

import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AppIconProviderModule_ProvideImplFactory implements Provider {
    public static AppIconProvider provideImpl(AppIconProviderModule appIconProviderModule, Provider provider) {
        appIconProviderModule.getClass();
        Object obj = provider.get();
        obj.getClass();
        return (AppIconProvider) obj;
    }
}
