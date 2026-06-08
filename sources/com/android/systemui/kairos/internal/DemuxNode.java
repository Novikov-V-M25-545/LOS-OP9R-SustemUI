package com.android.systemui.kairos.internal;

import androidx.collection.MutableScatterSet;
import com.android.systemui.kairos.internal.DemuxLifecycleState;
import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.internal.store.MapK;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DemuxNode implements SchedulableNode {
    public MutableMapK branchNodeByKey;
    public long epoch;
    public DemuxLifecycle lifecycle;
    public NameData nameData;
    public Schedulable.N schedulable;
    public DemuxActivator spec;
    public NodeConnection upstreamConnection;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BranchNode implements PushNode {
        public DownstreamSet downstreamSet;
        public Object key;
        public /* synthetic */ DemuxNode this$0;

        @Override // com.android.systemui.kairos.internal.PushNode
        public final void deactivateIfNeeded() {
            if (GraphKt.isEmpty(this.downstreamSet)) {
                this.this$0.removeDownstreamAndDeactivateIfNeeded(this.key);
            }
        }

        @Override // com.android.systemui.kairos.internal.PushNode
        public final DepthTracker getDepthTracker() {
            NodeConnection nodeConnection = this.this$0.upstreamConnection;
            if (nodeConnection == null) {
                nodeConnection = null;
            }
            return nodeConnection.schedulerUpstream.getDepthTracker();
        }

        @Override // com.android.systemui.kairos.internal.PullNode
        public final Object getPushEvent(EvalScope evalScope) {
            DemuxNode demuxNode = this.this$0;
            Object obj = this.key;
            NodeConnection nodeConnection = demuxNode.upstreamConnection;
            if (nodeConnection == null) {
                nodeConnection = null;
            }
            return MapsKt.getValue((Map) nodeConnection.directUpstream.getPushEvent(evalScope), obj);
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
                this.this$0.removeDownstreamAndDeactivateIfNeeded(this.key);
            }
        }

        @Override // com.android.systemui.kairos.internal.PushNode
        public final void scheduleDeactivationIfNeeded(EvalScope evalScope) {
            if (GraphKt.isEmpty(this.downstreamSet)) {
                evalScope.scheduleDeactivation(this);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.DemuxNode$adjustDirectUpstream$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements BiConsumer {
        public /* synthetic */ int $newDepth;
        public /* synthetic */ int $oldDepth;
        public /* synthetic */ SchedulerImpl $scheduler;

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((BranchNode) obj2).downstreamSet.adjustDirectUpstream(this.$scheduler, this.$oldDepth, this.$newDepth);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.DemuxNode$adjustIndirectUpstream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C06671 implements BiConsumer {
        public /* synthetic */ MutableScatterSet $additions;
        public /* synthetic */ int $newDepth;
        public /* synthetic */ int $oldDepth;
        public /* synthetic */ MutableScatterSet $removals;
        public /* synthetic */ SchedulerImpl $scheduler;

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((BranchNode) obj2).downstreamSet.adjustIndirectUpstream(this.$scheduler, this.$oldDepth, this.$newDepth, this.$removals, this.$additions);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.DemuxNode$moveDirectUpstreamToIndirect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C06681 implements BiConsumer {
        public /* synthetic */ int $newIndirectDepth;
        public /* synthetic */ MutableScatterSet $newIndirectSet;
        public /* synthetic */ int $oldDirectDepth;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ SchedulerImpl $scheduler;

        public /* synthetic */ C06681(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 0:
                    ((BranchNode) obj2).downstreamSet.moveDirectUpstreamToIndirect(this.$oldDirectDepth, this.$newIndirectDepth, this.$newIndirectSet, this.$scheduler);
                    break;
                default:
                    DownstreamSet downstreamSet = ((BranchNode) obj2).downstreamSet;
                    SchedulerImpl schedulerImpl = this.$scheduler;
                    downstreamSet.moveIndirectUpstreamToDirect(this.$oldDirectDepth, this.$newIndirectDepth, this.$newIndirectSet, schedulerImpl);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.DemuxNode$removeDirectUpstream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C06691 implements BiConsumer {
        public /* synthetic */ int $depth;
        public /* synthetic */ SchedulerImpl $scheduler;

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((BranchNode) obj2).downstreamSet.removeDirectUpstream(this.$scheduler, this.$depth);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.DemuxNode$removeIndirectUpstream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C06701 implements BiConsumer {
        public /* synthetic */ int $depth;
        public /* synthetic */ MutableScatterSet $indirectSet;
        public /* synthetic */ SchedulerImpl $scheduler;

        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((BranchNode) obj2).downstreamSet.removeIndirectUpstream(this.$scheduler, this.$depth, this.$indirectSet);
        }
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public final void adjustDirectUpstream(SchedulerImpl schedulerImpl, int i, int i2) {
        MutableMapK mutableMapK = this.branchNodeByKey;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$scheduler = schedulerImpl;
        anonymousClass1.$oldDepth = i;
        anonymousClass1.$newDepth = i2;
        VarHandle.storeStoreFence();
        mutableMapK.forEach(anonymousClass1);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public final void adjustIndirectUpstream(SchedulerImpl schedulerImpl, int i, int i2, MutableScatterSet mutableScatterSet, MutableScatterSet mutableScatterSet2) {
        MutableMapK mutableMapK = this.branchNodeByKey;
        C06671 c06671 = new C06671();
        c06671.$scheduler = schedulerImpl;
        c06671.$oldDepth = i;
        c06671.$newDepth = i2;
        c06671.$removals = mutableScatterSet;
        c06671.$additions = mutableScatterSet2;
        VarHandle.storeStoreFence();
        mutableMapK.forEach(c06671);
    }

    public final BranchNode getAndMaybeAddDownstream(Object obj) {
        MutableMapK mutableMapK = this.branchNodeByKey;
        Object obj2 = mutableMapK.get(obj);
        Object obj3 = obj2;
        if (obj2 == null) {
            BranchNode branchNode = new BranchNode();
            branchNode.this$0 = this;
            branchNode.key = obj;
            branchNode.downstreamSet = new DownstreamSet();
            VarHandle.storeStoreFence();
            mutableMapK.put(obj, branchNode);
            obj3 = branchNode;
        }
        return (BranchNode) obj3;
    }

    public final boolean hasCurrentValueLocked(EvalScope evalScope, Object obj) {
        if (evalScope.getEpoch() != this.epoch) {
            return false;
        }
        NodeConnection nodeConnection = this.upstreamConnection;
        if (nodeConnection == null) {
            nodeConnection = null;
        }
        return ((Map) nodeConnection.directUpstream.getPushEvent(evalScope)).containsKey(obj);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public final void moveDirectUpstreamToIndirect(int i, int i2, MutableScatterSet mutableScatterSet, SchedulerImpl schedulerImpl) {
        MutableMapK mutableMapK = this.branchNodeByKey;
        C06681 c06681 = new C06681(0);
        c06681.$scheduler = schedulerImpl;
        c06681.$oldDirectDepth = i;
        c06681.$newIndirectDepth = i2;
        c06681.$newIndirectSet = mutableScatterSet;
        VarHandle.storeStoreFence();
        mutableMapK.forEach(c06681);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public final void moveIndirectUpstreamToDirect(int i, int i2, MutableScatterSet mutableScatterSet, SchedulerImpl schedulerImpl) {
        MutableMapK mutableMapK = this.branchNodeByKey;
        C06681 c06681 = new C06681(1);
        c06681.$scheduler = schedulerImpl;
        c06681.$oldDirectDepth = i;
        c06681.$newIndirectSet = mutableScatterSet;
        c06681.$newIndirectDepth = i2;
        VarHandle.storeStoreFence();
        mutableMapK.forEach(c06681);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public final void removeDirectUpstream(SchedulerImpl schedulerImpl, int i) {
        this.lifecycle.lifecycleState = DemuxLifecycleState.Dead.INSTANCE;
        MutableMapK mutableMapK = this.branchNodeByKey;
        C06691 c06691 = new C06691();
        c06691.$scheduler = schedulerImpl;
        c06691.$depth = i;
        VarHandle.storeStoreFence();
        mutableMapK.forEach(c06691);
    }

    public final void removeDownstreamAndDeactivateIfNeeded(Object obj) {
        this.branchNodeByKey.remove(obj);
        if (this.branchNodeByKey.isEmpty()) {
            this.lifecycle.lifecycleState = new DemuxLifecycleState.Inactive(this.spec);
            NodeConnection nodeConnection = this.upstreamConnection;
            if (nodeConnection == null) {
                nodeConnection = null;
            }
            EventsImplKt.removeDownstreamAndDeactivateIfNeeded(nodeConnection, this.schedulable);
        }
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public final void removeIndirectUpstream(SchedulerImpl schedulerImpl, int i, MutableScatterSet mutableScatterSet) {
        this.lifecycle.lifecycleState = DemuxLifecycleState.Dead.INSTANCE;
        MutableMapK mutableMapK = this.branchNodeByKey;
        C06701 c06701 = new C06701();
        c06701.$scheduler = schedulerImpl;
        c06701.$depth = i;
        c06701.$indirectSet = mutableScatterSet;
        VarHandle.storeStoreFence();
        mutableMapK.forEach(c06701);
    }

    @Override // com.android.systemui.kairos.internal.SchedulableNode
    public final void schedule(EvalScope evalScope) {
        NodeConnection nodeConnection = this.upstreamConnection;
        if (nodeConnection == null) {
            nodeConnection = null;
        }
        MapK mapK = (MapK) nodeConnection.directUpstream.getPushEvent(evalScope);
        this.epoch = evalScope.getEpoch();
        DemuxNode$schedule$2$1 demuxNode$schedule$2$1 = new DemuxNode$schedule$2$1();
        demuxNode$schedule$2$1.this$0 = this;
        demuxNode$schedule$2$1.$evalScope = evalScope;
        VarHandle.storeStoreFence();
        mapK.forEach(demuxNode$schedule$2$1);
    }

    public final String toString() {
        return super.toString() + "[" + this.nameData + "]";
    }
}
