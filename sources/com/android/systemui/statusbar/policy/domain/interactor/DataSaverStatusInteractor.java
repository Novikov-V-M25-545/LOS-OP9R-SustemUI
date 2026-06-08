package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DataSaverStatusInteractor {
    public final DataSaverControllerImpl controller;
    public final ReadonlyStateFlow isEnabled;

    public DataSaverStatusInteractor(DataSaverControllerImpl dataSaverControllerImpl, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.controller = dataSaverControllerImpl;
        this.isEnabled = FlowKt.stateIn(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DataSaverStatusInteractor$isEnabled$1(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(dataSaverControllerImpl.mPolicyManager.getRestrictBackground()));
    }
}
