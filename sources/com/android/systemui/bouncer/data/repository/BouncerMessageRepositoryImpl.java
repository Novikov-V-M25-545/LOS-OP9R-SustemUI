package com.android.systemui.bouncer.data.repository;

import android.hardware.biometrics.BiometricSourceType;
import com.android.systemui.bouncer.shared.model.BouncerMessageModel;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerMessageRepositoryImpl {
    public final StateFlowImpl _bouncerMessage;
    public final StateFlowImpl bouncerMessage;
    public BiometricSourceType messageSource;

    public BouncerMessageRepositoryImpl() {
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(new BouncerMessageModel(null, null));
        this._bouncerMessage = stateFlowImplMutableStateFlow;
        this.bouncerMessage = stateFlowImplMutableStateFlow;
    }
}
