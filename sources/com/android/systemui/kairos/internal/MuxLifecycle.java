package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxLifecycleState;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.internal.util.HashStringKt;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuxLifecycle implements EventsImpl {
    public MuxLifecycleState lifecycleState;

    public MuxLifecycle(MuxLifecycleState.Inactive inactive) {
        this.lifecycleState = inactive;
    }

    @Override // com.android.systemui.kairos.internal.EventsImpl
    public final ActivationResult activate(EvalScope evalScope, Schedulable schedulable) {
        MuxLifecycleState muxLifecycleState;
        MuxLifecycleState muxLifecycleState2 = this.lifecycleState;
        if (!(muxLifecycleState2 instanceof MuxLifecycleState.Dead)) {
            if (muxLifecycleState2 instanceof MuxLifecycleState.Active) {
                MuxNode muxNode = ((MuxLifecycleState.Active) muxLifecycleState2).node;
                muxNode.downstreamSet.add(schedulable);
                return new ActivationResult(new NodeConnection(muxNode, muxNode), muxNode.transactionCache.epoch == evalScope.getEpoch());
            }
            if (!(muxLifecycleState2 instanceof MuxLifecycleState.Inactive)) {
                throw new NoWhenBranchMatchedException();
            }
            Pair pairActivate = ((MuxLifecycleState.Inactive) muxLifecycleState2).spec.activate(evalScope, this);
            MuxLifecycleState.Dead dead = MuxLifecycleState.Dead.INSTANCE;
            if (pairActivate == null) {
                muxLifecycleState = dead;
            } else {
                MuxNode muxNode2 = (MuxNode) pairActivate.getFirst();
                MuxLifecycleState.Active active = new MuxLifecycleState.Active();
                active.node = muxNode2;
                VarHandle.storeStoreFence();
                muxLifecycleState = active;
            }
            this.lifecycleState = muxLifecycleState;
            if (pairActivate != null) {
                MuxNode muxNode3 = (MuxNode) pairActivate.component1();
                Function0 function0 = (Function0) pairActivate.component2();
                if (function0 != null && !((Boolean) function0.invoke()).booleanValue()) {
                    MutableMapK mutableMapK = muxNode3.switchedIn;
                    if (mutableMapK == null) {
                        mutableMapK = null;
                    }
                    if (mutableMapK.isEmpty()) {
                        this.lifecycleState = dead;
                        return null;
                    }
                }
                muxNode3.downstreamSet.add(schedulable);
                return new ActivationResult(new NodeConnection(muxNode3, muxNode3), false);
            }
        }
        return null;
    }

    public final String toString() {
        return "MuxLifecycle[" + HashStringKt.getHashString(this) + "][" + this.lifecycleState + "]";
    }
}
