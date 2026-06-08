package com.android.systemui.qs.panels.data.repository;

import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSPanelAppearanceRepository {
    public final StateFlowImpl _qsPanelShape;
    public final ReadonlyStateFlow qsPanelShape;

    public QSPanelAppearanceRepository() {
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._qsPanelShape = stateFlowImplMutableStateFlow;
        this.qsPanelShape = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
    }
}
