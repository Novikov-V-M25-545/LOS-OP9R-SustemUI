package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.DeferredValue;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.kairos.Transactional;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class EvalScopeImpl implements EvalScope, NetworkScope, DeferScope, TransactionScope {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public /* synthetic */ Network $$delegate_0;
    public /* synthetic */ DeferScope $$delegate_1;
    public Lazy now$delegate;

    static {
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(EvalScopeImpl.class, "result");
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{mutablePropertyReference0Impl};
    }

    @Override // com.android.systemui.kairos.internal.DeferScope
    public final void deferAction(Function0 function0) {
        this.$$delegate_1.deferAction(function0);
    }

    @Override // com.android.systemui.kairos.internal.DeferScope
    public final Lazy deferAsync(Function0 function0) {
        return this.$$delegate_1.deferAsync(function0);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final DeferredValue deferredTransactionScope(Function1 function1) {
        EvalScopeImpl$$ExternalSyntheticLambda1 evalScopeImpl$$ExternalSyntheticLambda1 = new EvalScopeImpl$$ExternalSyntheticLambda1(2);
        evalScopeImpl$$ExternalSyntheticLambda1.f$0 = function1;
        evalScopeImpl$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        return new DeferredValue(this.$$delegate_1.deferAsync(evalScopeImpl$$ExternalSyntheticLambda1));
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final SchedulerImpl getCompactor() {
        return this.$$delegate_0.compactor;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final long getEpoch() {
        return this.$$delegate_0.epoch;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final Network getNetwork() {
        Network network = this.$$delegate_0;
        network.getClass();
        return network;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final Object getNetworkId() {
        return this.$$delegate_0.networkId;
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final Events getNow() {
        return (Events) this.now$delegate.getValue();
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final SchedulerImpl getScheduler() {
        return this.$$delegate_0.scheduler;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final TransactionStore getTransactionStore() {
        return this.$$delegate_0.transactionStore;
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final Object sample(Transactional transactional) {
        EvalScopeImpl$$ExternalSyntheticLambda1 evalScopeImpl$$ExternalSyntheticLambda1 = new EvalScopeImpl$$ExternalSyntheticLambda1(1);
        evalScopeImpl$$ExternalSyntheticLambda1.f$1 = this;
        evalScopeImpl$$ExternalSyntheticLambda1.f$0 = transactional;
        VarHandle.storeStoreFence();
        return this.$$delegate_1.deferAsync(evalScopeImpl$$ExternalSyntheticLambda1).getValue();
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final DeferredValue sampleDeferred(State state) {
        EvalScopeImpl$$ExternalSyntheticLambda1 evalScopeImpl$$ExternalSyntheticLambda1 = new EvalScopeImpl$$ExternalSyntheticLambda1(0);
        evalScopeImpl$$ExternalSyntheticLambda1.f$0 = state;
        evalScopeImpl$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        return new DeferredValue(this.$$delegate_1.deferAsync(evalScopeImpl$$ExternalSyntheticLambda1));
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleDeactivation(Output output) {
        this.$$delegate_0.scheduleDeactivation(output);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleDispatchedOutput(CoroutineDispatcher coroutineDispatcher, BuildScopeImpl$$ExternalSyntheticLambda3 buildScopeImpl$$ExternalSyntheticLambda3) {
        this.$$delegate_0.scheduleDispatchedOutput(coroutineDispatcher, buildScopeImpl$$ExternalSyntheticLambda3);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleMuxMover(MuxDeferredNode muxDeferredNode) {
        this.$$delegate_0.scheduleMuxMover(muxDeferredNode);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleOutput(Output output) {
        this.$$delegate_0.scheduleOutput(output);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleDeactivation(PushNode pushNode) {
        this.$$delegate_0.scheduleDeactivation(pushNode);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final Object sample(State state) {
        return sampleDeferred(state).unwrapped.getValue();
    }
}
