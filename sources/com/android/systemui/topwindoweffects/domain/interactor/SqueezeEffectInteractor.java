package com.android.systemui.topwindoweffects.domain.interactor;

import com.android.systemui.topwindoweffects.data.repository.SqueezeEffectRepositoryImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SqueezeEffectInteractor {
    public final ReadonlyStateFlow isPowerButtonLongPressed;
    public final Flow powerButtonSemantics;
    public final SqueezeEffectRepositoryImpl squeezeEffectRepository;

    public SqueezeEffectInteractor(SqueezeEffectRepositoryImpl squeezeEffectRepositoryImpl) {
        this.squeezeEffectRepository = squeezeEffectRepositoryImpl;
        squeezeEffectRepositoryImpl.getClass();
        ReadonlyStateFlow readonlyStateFlow = squeezeEffectRepositoryImpl.isPowerButtonLongPressed;
        this.isPowerButtonLongPressed = readonlyStateFlow;
        this.powerButtonSemantics = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(FlowKt.combine(squeezeEffectRepositoryImpl.isEffectEnabled, squeezeEffectRepositoryImpl.isPowerButtonPressedAsSingleGesture, readonlyStateFlow, new SqueezeEffectInteractor$powerButtonSemantics$1(this, null))));
    }
}
