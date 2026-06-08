package com.android.systemui.media.remedia.data;

import com.android.systemui.media.remedia.data.repository.MediaPipelineRepository;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaDataModule_Companion_ProvidesMediaPipelineRepositoryFactory implements Provider {
    public static MediaPipelineRepository providesMediaPipelineRepository(Provider provider) {
        MediaPipelineRepository mediaPipelineRepository = (MediaPipelineRepository) provider.get();
        mediaPipelineRepository.getClass();
        return mediaPipelineRepository;
    }
}
