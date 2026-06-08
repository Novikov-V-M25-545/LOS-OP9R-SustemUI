package com.android.systemui.kairos.internal;

import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface NetworkScope {
    SchedulerImpl getCompactor();

    long getEpoch();

    Network getNetwork();

    Object getNetworkId();

    SchedulerImpl getScheduler();

    TransactionStore getTransactionStore();

    void scheduleDeactivation(Output output);

    void scheduleDeactivation(PushNode pushNode);

    void scheduleDispatchedOutput(CoroutineDispatcher coroutineDispatcher, BuildScopeImpl$$ExternalSyntheticLambda3 buildScopeImpl$$ExternalSyntheticLambda3);

    void scheduleMuxMover(MuxDeferredNode muxDeferredNode);

    void scheduleOutput(Output output);
}
