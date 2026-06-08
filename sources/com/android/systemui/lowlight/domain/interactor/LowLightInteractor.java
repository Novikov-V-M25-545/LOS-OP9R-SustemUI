package com.android.systemui.lowlight.domain.interactor;

import com.android.systemui.lowlight.data.repository.LowLightRepositoryImpl;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LowLightInteractor {
    public final CoroutineDispatcher bgDispatcher;
    public final LowLightSettingsInteractor lowLightSettingsInteractor;
    public final LowLightRepositoryImpl repository;

    public LowLightInteractor(LowLightRepositoryImpl lowLightRepositoryImpl, LowLightSettingsInteractor lowLightSettingsInteractor, CoroutineDispatcher coroutineDispatcher) {
        this.repository = lowLightRepositoryImpl;
        this.lowLightSettingsInteractor = lowLightSettingsInteractor;
        this.bgDispatcher = coroutineDispatcher;
    }
}
