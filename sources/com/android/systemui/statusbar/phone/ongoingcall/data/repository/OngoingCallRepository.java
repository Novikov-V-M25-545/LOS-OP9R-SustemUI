package com.android.systemui.statusbar.phone.ongoingcall.data.repository;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OngoingCallRepository {
    public final StateFlowImpl _ongoingCallState;
    public final ReadonlyStateFlow ongoingCallState;

    public OngoingCallRepository(LogBuffer logBuffer) {
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(OngoingCallModel.NoCall.INSTANCE);
        this._ongoingCallState = stateFlowImplMutableStateFlow;
        this.ongoingCallState = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
    }
}
