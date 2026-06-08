package com.android.systemui.communal.posturing.data.repository;

import com.android.systemui.communal.posturing.data.model.PositionState;
import com.android.systemui.communal.posturing.shared.model.ConfidenceLevel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NoOpPosturingRepository {
    public final ReadonlyStateFlow positionState;

    public NoOpPosturingRepository() {
        PositionState positionState = new PositionState();
        ConfidenceLevel.Unknown unknown = ConfidenceLevel.Unknown.INSTANCE;
        positionState.stationary = unknown;
        positionState.orientation = unknown;
        VarHandle.storeStoreFence();
        this.positionState = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(positionState));
    }
}
