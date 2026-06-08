package com.android.systemui.statusbar.systemstatusicons.data.repository;

import kotlin.collections.ArraysKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OrderedIconSlotNamesRepository {
    public final StateFlowImpl _orderedIconSlotNames;
    public final ReadonlyStateFlow orderedIconSlotNames;

    public OrderedIconSlotNamesRepository(String[] strArr) {
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(ArraysKt.toList(strArr));
        this._orderedIconSlotNames = stateFlowImplMutableStateFlow;
        this.orderedIconSlotNames = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
    }
}
