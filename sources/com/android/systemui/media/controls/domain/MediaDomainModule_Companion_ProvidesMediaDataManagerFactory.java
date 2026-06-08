package com.android.systemui.media.controls.domain;

import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaDomainModule_Companion_ProvidesMediaDataManagerFactory implements Provider {
    public static MediaDataManager providesMediaDataManager(Provider provider) {
        Object obj = provider.get();
        obj.getClass();
        return (MediaDataManager) obj;
    }
}
