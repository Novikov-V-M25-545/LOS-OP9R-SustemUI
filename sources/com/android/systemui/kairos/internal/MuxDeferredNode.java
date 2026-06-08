package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.MuxLifecycleState;
import com.android.systemui.kairos.internal.MuxNode;
import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.internal.store.MapK;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.internal.util.HashStringKt;
import java.util.function.BiConsumer;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuxDeferredNode extends MuxNode {
    public Iterable patchData;
    public NodeConnection patches;
    public Schedulable.M schedulable;
    public MuxDeferredActivator spec;

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.MuxDeferredNode$doDeactivate$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements BiConsumer {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            MuxNode.BranchNode branchNode = (MuxNode.BranchNode) obj2;
            NodeConnection nodeConnection = branchNode.upstream;
            if (nodeConnection == null) {
                nodeConnection = null;
            }
            EventsImplKt.removeDownstreamAndDeactivateIfNeeded(nodeConnection, branchNode.schedulable);
        }
    }

    @Override // com.android.systemui.kairos.internal.MuxNode
    public final void doDeactivate() {
        if (!GraphKt.isEmpty(this.downstreamSet)) {
            throw new IllegalStateException("cannot deactivate a node with downstreams");
        }
        MuxLifecycle muxLifecycle = this.lifecycle;
        if (muxLifecycle.lifecycleState instanceof MuxLifecycleState.Active) {
            if (this.depthTracker.isDirty()) {
                throw new IllegalStateException("cannot deactivate with dirty depth tracker");
            }
            muxLifecycle.lifecycleState = new MuxLifecycleState.Inactive(this.spec);
            MutableMapK mutableMapK = this.switchedIn;
            if (mutableMapK == null) {
                mutableMapK = null;
            }
            mutableMapK.forEach(AnonymousClass3.INSTANCE);
            NodeConnection nodeConnection = this.patches;
            if (nodeConnection != null) {
                nodeConnection.schedulerUpstream.removeDownstreamAndDeactivateIfNeeded(this.schedulable);
            }
        }
    }

    @Override // com.android.systemui.kairos.internal.PullNode
    public final Object getPushEvent(EvalScope evalScope) {
        return (MapK) this.transactionCache.getCurrentValue(evalScope);
    }

    public final String toString() {
        return Reflection.getOrCreateKotlinClass(MuxDeferredNode.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }

    @Override // com.android.systemui.kairos.internal.MuxNode
    public final void visit(EvalScope evalScope) {
        TransactionCache transactionCache = this.transactionCache;
        if (transactionCache.epoch >= evalScope.getEpoch()) {
            throw new IllegalStateException("node unexpectedly visited multiple times in transaction");
        }
        MutableMapK mutableMapK = this.upstreamData;
        if (mutableMapK == null) {
            mutableMapK = null;
        }
        boolean zIsEmpty = mutableMapK.isEmpty();
        MutableMapK mutableMapK2 = this.upstreamData;
        if (mutableMapK2 == null) {
            mutableMapK2 = null;
        }
        MapK onlyCopy = mutableMapK2.readOnlyCopy();
        MutableMapK mutableMapK3 = this.upstreamData;
        (mutableMapK3 != null ? mutableMapK3 : null).clear();
        DepthTracker depthTracker = this.depthTracker;
        boolean zIsDirty = depthTracker.isDirty();
        if (!zIsEmpty || zIsDirty) {
            DownstreamSet downstreamSet = this.downstreamSet;
            if (zIsDirty) {
                depthTracker.applyChanges(evalScope.getScheduler(), downstreamSet, this);
            }
            if (zIsEmpty) {
                return;
            }
            transactionCache.put(evalScope, onlyCopy);
            if (GraphKt.scheduleAll(downstreamSet, evalScope)) {
                return;
            }
            evalScope.scheduleDeactivation(this);
        }
    }
}
