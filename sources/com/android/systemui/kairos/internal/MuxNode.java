package com.android.systemui.kairos.internal;

import androidx.collection.MutableScatterSet;
import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MuxNode implements PushNode {
    public final DepthTracker depthTracker;
    public final DownstreamSet downstreamSet;
    public final MuxLifecycle lifecycle;
    public boolean markedForCompaction;
    public boolean markedForEvaluation;
    public final NameData nameData;
    public MutableMapK switchedIn;
    public final TransactionCache transactionCache;
    public MutableMapK upstreamData;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BranchNode implements SchedulableNode {
        public final Object key;
        public final Schedulable.N schedulable = new Schedulable.N(this);
        public NodeConnection upstream;

        public BranchNode(Object obj) {
            this.key = obj;
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public final void adjustDirectUpstream(SchedulerImpl schedulerImpl, int i, int i2) {
            MuxNode muxNode = MuxNode.this;
            DepthTracker depthTracker = muxNode.depthTracker;
            if (depthTracker.addDirectUpstream(i2, Integer.valueOf(i))) {
                depthTracker.schedule(schedulerImpl, muxNode);
            }
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public final void adjustIndirectUpstream(SchedulerImpl schedulerImpl, int i, int i2, MutableScatterSet mutableScatterSet, MutableScatterSet mutableScatterSet2) {
            MuxNode.this.adjustIndirectUpstream(schedulerImpl, i, i2, mutableScatterSet, mutableScatterSet2);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public final void moveDirectUpstreamToIndirect(int i, int i2, MutableScatterSet mutableScatterSet, SchedulerImpl schedulerImpl) {
            MuxNode.this.moveDirectUpstreamToIndirect(i, i2, mutableScatterSet, schedulerImpl);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public final void moveIndirectUpstreamToDirect(int i, int i2, MutableScatterSet mutableScatterSet, SchedulerImpl schedulerImpl) {
            MuxNode.this.moveIndirectUpstreamToDirect(i, i2, mutableScatterSet, schedulerImpl);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public final void removeDirectUpstream(SchedulerImpl schedulerImpl, int i) {
            MuxNode muxNode = MuxNode.this;
            DepthTracker depthTracker = muxNode.depthTracker;
            MutableMapK mutableMapK = muxNode.switchedIn;
            if (mutableMapK == null) {
                mutableMapK = null;
            }
            mutableMapK.remove(this.key);
            if (depthTracker.removeDirectUpstream(i)) {
                depthTracker.schedule(schedulerImpl, muxNode);
            }
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public final void removeIndirectUpstream(SchedulerImpl schedulerImpl, int i, MutableScatterSet mutableScatterSet) {
            MuxNode muxNode = MuxNode.this;
            DepthTracker depthTracker = muxNode.depthTracker;
            MutableMapK mutableMapK = muxNode.switchedIn;
            if (mutableMapK == null) {
                mutableMapK = null;
            }
            mutableMapK.remove(this.key);
            if (depthTracker.removeIndirectUpstream(i) || DepthTracker.updateIndirectRoots$default(depthTracker, null, mutableScatterSet, null, 5)) {
                depthTracker.schedule(schedulerImpl, muxNode);
            }
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public final void schedule(EvalScope evalScope) {
            MuxNode muxNode = MuxNode.this;
            MutableMapK mutableMapK = muxNode.upstreamData;
            if (mutableMapK == null) {
                mutableMapK = null;
            }
            NodeConnection nodeConnection = this.upstream;
            mutableMapK.put(this.key, (nodeConnection != null ? nodeConnection : null).directUpstream);
            muxNode.depthTracker.schedule(evalScope.getScheduler(), muxNode);
        }

        public final String toString() {
            return "MuxBranchNode(key=" + this.key + ", mux=" + MuxNode.this + ")";
        }
    }

    public MuxNode(NameData nameData, MuxLifecycle muxLifecycle) {
        this.nameData = nameData;
        this.lifecycle = muxLifecycle;
        TaggingKt.forceInit(nameData);
        this.downstreamSet = new DownstreamSet();
        this.depthTracker = new DepthTracker();
        this.transactionCache = new TransactionCache();
    }

    public final void adjustIndirectUpstream(SchedulerImpl schedulerImpl, int i, int i2, MutableScatterSet mutableScatterSet, MutableScatterSet mutableScatterSet2) {
        Integer numValueOf = Integer.valueOf(i);
        DepthTracker depthTracker = this.depthTracker;
        if (depthTracker.addIndirectUpstream(i2, numValueOf) || depthTracker.updateIndirectRoots(mutableScatterSet2, mutableScatterSet, this instanceof MuxDeferredNode ? (MuxDeferredNode) this : null)) {
            depthTracker.schedule(schedulerImpl, this);
        }
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void deactivateIfNeeded() {
        if (GraphKt.isEmpty(this.downstreamSet)) {
            doDeactivate();
        }
    }

    public abstract void doDeactivate();

    @Override // com.android.systemui.kairos.internal.PushNode
    public final DepthTracker getDepthTracker() {
        return this.depthTracker;
    }

    public final void moveDirectUpstreamToIndirect(int i, int i2, MutableScatterSet mutableScatterSet, SchedulerImpl schedulerImpl) {
        DepthTracker depthTracker = this.depthTracker;
        if ((depthTracker.removeDirectUpstream(i) | depthTracker.addIndirectUpstream(i2, null)) || DepthTracker.updateIndirectRoots$default(depthTracker, mutableScatterSet, null, this instanceof MuxDeferredNode ? (MuxDeferredNode) this : null, 2)) {
            depthTracker.schedule(schedulerImpl, this);
        }
    }

    public final void moveIndirectUpstreamToDirect(int i, int i2, MutableScatterSet mutableScatterSet, SchedulerImpl schedulerImpl) {
        DepthTracker depthTracker = this.depthTracker;
        if ((depthTracker.removeIndirectUpstream(i) | depthTracker.addDirectUpstream(i2, null)) || DepthTracker.updateIndirectRoots$default(depthTracker, null, mutableScatterSet, null, 5)) {
            depthTracker.schedule(schedulerImpl, this);
        }
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void removeDownstream(Schedulable.N n) {
        this.downstreamSet.remove(n);
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void removeDownstreamAndDeactivateIfNeeded(Schedulable schedulable) {
        DownstreamSet downstreamSet = this.downstreamSet;
        downstreamSet.remove(schedulable);
        if (GraphKt.isEmpty(downstreamSet)) {
            doDeactivate();
        }
    }

    @Override // com.android.systemui.kairos.internal.PushNode
    public final void scheduleDeactivationIfNeeded(EvalScope evalScope) {
        if (GraphKt.isEmpty(this.downstreamSet)) {
            evalScope.scheduleDeactivation(this);
        }
    }

    public abstract void visit(EvalScope evalScope);
}
