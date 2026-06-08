package com.android.systemui.statusbar.pipeline.dagger;

import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarPipelineModule_Companion_ProvideFirstMobileSubShowingNetworkTypeIconProviderFactory implements Provider {
    public static StatusBarPipelineModule$Companion$provideFirstMobileSubShowingNetworkTypeIconProvider$2 provideFirstMobileSubShowingNetworkTypeIconProvider(Provider provider) {
        StatusBarPipelineModule$Companion$provideFirstMobileSubShowingNetworkTypeIconProvider$2 statusBarPipelineModule$Companion$provideFirstMobileSubShowingNetworkTypeIconProvider$2 = new StatusBarPipelineModule$Companion$provideFirstMobileSubShowingNetworkTypeIconProvider$2();
        statusBarPipelineModule$Companion$provideFirstMobileSubShowingNetworkTypeIconProvider$2.$mobileIconsViewModel = provider;
        VarHandle.storeStoreFence();
        return statusBarPipelineModule$Companion$provideFirstMobileSubShowingNetworkTypeIconProvider$2;
    }
}
