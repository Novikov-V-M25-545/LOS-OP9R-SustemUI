package com.android.systemui.keyguard.data.repository;

import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PulseExpansionRepository extends FlowDumperImpl {
    public final MutableStateFlow isPulseExpanding;

    public PulseExpansionRepository(DumpManager dumpManager) {
        super(dumpManager);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        dumpValue("pulseExpanding", stateFlowImplMutableStateFlow);
        this.isPulseExpanding = stateFlowImplMutableStateFlow;
    }
}
