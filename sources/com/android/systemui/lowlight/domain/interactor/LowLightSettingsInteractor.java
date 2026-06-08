package com.android.systemui.lowlight.domain.interactor;

import com.android.systemui.lowlight.data.repository.LowLightSettingsRepositoryImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LowLightSettingsInteractor {
    public final Flow lowLightDisplayBehavior;
    public final LowLightSettingsRepositoryImpl settingsRepository;

    public LowLightSettingsInteractor(LowLightSettingsRepositoryImpl lowLightSettingsRepositoryImpl) {
        this.settingsRepository = lowLightSettingsRepositoryImpl;
        this.lowLightDisplayBehavior = lowLightSettingsRepositoryImpl.getLowLightDisplayBehavior();
        FlowKt.flowOn(lowLightSettingsRepositoryImpl.secureSettingsRepository.boolSetting("low_light_display_behavior_enabled", ((Boolean) lowLightSettingsRepositoryImpl.lowLightDisplayBehaviorEnabledDefault$delegate.getValue()).booleanValue()), lowLightSettingsRepositoryImpl.bgDispatcher);
    }
}
