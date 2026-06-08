package com.android.systemui.assist.data.repository;

import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AssistRepository {
    public final SharedFlowImpl _latestInvocationType;
    public final ReadonlySharedFlow latestInvocationType;

    public AssistRepository() {
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2);
        this._latestInvocationType = sharedFlowImplMutableSharedFlow$default;
        this.latestInvocationType = new ReadonlySharedFlow(sharedFlowImplMutableSharedFlow$default);
    }
}
