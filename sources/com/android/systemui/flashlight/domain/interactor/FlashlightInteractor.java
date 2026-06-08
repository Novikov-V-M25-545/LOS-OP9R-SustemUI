package com.android.systemui.flashlight.domain.interactor;

import com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlashlightInteractor {
    public final FlashlightRepositoryImpl repository;
    public final ReadonlyStateFlow state;

    public FlashlightInteractor(FlashlightRepositoryImpl flashlightRepositoryImpl) {
        this.repository = flashlightRepositoryImpl;
        this.state = flashlightRepositoryImpl.state;
    }
}
