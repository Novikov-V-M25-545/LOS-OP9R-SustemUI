package com.android.systemui.kairos.internal;

import androidx.collection.MutableScatterSet;
import com.android.systemui.kairos.internal.MuxLifecycleState;
import com.android.systemui.kairos.internal.MuxNode;
import com.android.systemui.kairos.internal.Schedulable;
import com.android.systemui.kairos.internal.store.MapK;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.internal.util.HashStringKt;
import com.android.systemui.kairos.util.Maybe;
import java.util.ArrayList;
import java.util.Map;
import java.util.function.BiConsumer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MuxPromptNode extends MuxNode {
    public Iterable patchData;
    public PatchNode patches;
    public MuxPromptActivator spec;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PatchNode implements SchedulableNode {
        public Schedulable.N schedulable;
        public /* synthetic */ MuxPromptNode this$0;
        public NodeConnection upstream;

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public final void adjustDirectUpstream(SchedulerImpl schedulerImpl, int i, int i2) {
            MuxPromptNode muxPromptNode = this.this$0;
            DepthTracker depthTracker = muxPromptNode.depthTracker;
            if (depthTracker.addDirectUpstream(i2, Integer.valueOf(i))) {
                depthTracker.schedule(schedulerImpl, muxPromptNode);
            }
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public final void adjustIndirectUpstream(SchedulerImpl schedulerImpl, int i, int i2, MutableScatterSet mutableScatterSet, MutableScatterSet mutableScatterSet2) {
            this.this$0.adjustIndirectUpstream(schedulerImpl, i, i2, mutableScatterSet, mutableScatterSet2);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public final void moveDirectUpstreamToIndirect(int i, int i2, MutableScatterSet mutableScatterSet, SchedulerImpl schedulerImpl) {
            this.this$0.moveDirectUpstreamToIndirect(i, i2, mutableScatterSet, schedulerImpl);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public final void moveIndirectUpstreamToDirect(int i, int i2, MutableScatterSet mutableScatterSet, SchedulerImpl schedulerImpl) {
            this.this$0.moveIndirectUpstreamToDirect(i, i2, mutableScatterSet, schedulerImpl);
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public final void removeDirectUpstream(SchedulerImpl schedulerImpl, int i) {
            MuxPromptNode muxPromptNode = this.this$0;
            muxPromptNode.patches = null;
            DepthTracker depthTracker = muxPromptNode.depthTracker;
            if (depthTracker.removeDirectUpstream(i)) {
                depthTracker.schedule(schedulerImpl, muxPromptNode);
            }
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public final void removeIndirectUpstream(SchedulerImpl schedulerImpl, int i, MutableScatterSet mutableScatterSet) {
            MuxPromptNode muxPromptNode = this.this$0;
            muxPromptNode.patches = null;
            DepthTracker depthTracker = muxPromptNode.depthTracker;
            if (depthTracker.removeIndirectUpstream(i) || DepthTracker.updateIndirectRoots$default(depthTracker, null, mutableScatterSet, null, 5)) {
                depthTracker.schedule(schedulerImpl, muxPromptNode);
            }
        }

        @Override // com.android.systemui.kairos.internal.SchedulableNode
        public final void schedule(EvalScope evalScope) {
            MuxPromptNode muxPromptNode = this.this$0;
            NodeConnection nodeConnection = this.upstream;
            if (nodeConnection == null) {
                nodeConnection = null;
            }
            muxPromptNode.patchData = (Iterable) nodeConnection.directUpstream.getPushEvent(evalScope);
            muxPromptNode.depthTracker.schedule(evalScope.getScheduler(), muxPromptNode);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.MuxPromptNode$doDeactivate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements BiConsumer {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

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
        MuxLifecycle muxLifecycle = this.lifecycle;
        if (muxLifecycle.lifecycleState instanceof MuxLifecycleState.Active) {
            muxLifecycle.lifecycleState = new MuxLifecycleState.Inactive(this.spec);
            MutableMapK mutableMapK = this.switchedIn;
            if (mutableMapK == null) {
                mutableMapK = null;
            }
            mutableMapK.forEach(AnonymousClass1.INSTANCE);
            PatchNode patchNode = this.patches;
            if (patchNode != null) {
                NodeConnection nodeConnection = patchNode.upstream;
                EventsImplKt.removeDownstreamAndDeactivateIfNeeded(nodeConnection != null ? nodeConnection : null, patchNode.schedulable);
            }
        }
    }

    @Override // com.android.systemui.kairos.internal.PullNode
    public final Object getPushEvent(EvalScope evalScope) {
        return (MapK) this.transactionCache.getCurrentValue(evalScope);
    }

    public final String toString() {
        return Reflection.getOrCreateKotlinClass(MuxPromptNode.class).getSimpleName() + "@" + HashStringKt.getHashString(this) + "[" + this.nameData + "]";
    }

    @Override // com.android.systemui.kairos.internal.MuxNode
    public final void visit(EvalScope evalScope) {
        TransactionCache transactionCache = this.transactionCache;
        if (transactionCache.epoch >= evalScope.getEpoch()) {
            throw new IllegalStateException("node unexpectedly visited multiple times in transaction");
        }
        Iterable<Map.Entry> iterable = this.patchData;
        this.patchData = null;
        DepthTracker depthTracker = this.depthTracker;
        if (iterable != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : iterable) {
                Object key = entry.getKey();
                Maybe maybe = (Maybe) entry.getValue();
                if (maybe instanceof Maybe.Present) {
                    arrayList.add(new Pair(key, ((Maybe.Present) maybe).value));
                } else {
                    if (!Intrinsics.areEqual(maybe, Maybe.Absent.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    arrayList2.add(key);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                MutableMapK mutableMapK = this.switchedIn;
                if (mutableMapK == null) {
                    mutableMapK = null;
                }
                MuxNode.BranchNode branchNode = (MuxNode.BranchNode) mutableMapK.remove(obj);
                if (branchNode != null) {
                    NodeConnection nodeConnection = branchNode.upstream;
                    if (nodeConnection == null) {
                        nodeConnection = null;
                    }
                    arrayList3.add(nodeConnection);
                    nodeConnection.schedulerUpstream.removeDownstream(branchNode.schedulable);
                    PushNode pushNode = nodeConnection.schedulerUpstream;
                    if (pushNode.getDepthTracker().snapshotIsDirect) {
                        depthTracker.removeDirectUpstream(pushNode.getDepthTracker().snapshotDirectDepth);
                    } else {
                        depthTracker.removeIndirectUpstream(pushNode.getDepthTracker().snapshotIndirectDepth);
                        DepthTracker.updateIndirectRoots$default(depthTracker, null, pushNode.getDepthTracker().getSnapshotIndirectRoots(), null, 5);
                    }
                }
            }
            int size2 = arrayList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size2; i2++) {
                Pair pair = (Pair) arrayList.get(i2);
                Object objComponent1 = pair.component1();
                EventsImpl eventsImpl = (EventsImpl) pair.component2();
                MutableMapK mutableMapK2 = this.switchedIn;
                if (mutableMapK2 == null) {
                    mutableMapK2 = null;
                }
                MuxNode.BranchNode branchNode2 = (MuxNode.BranchNode) mutableMapK2.remove(objComponent1);
                if (branchNode2 != null) {
                    NodeConnection nodeConnection2 = branchNode2.upstream;
                    if (nodeConnection2 == null) {
                        nodeConnection2 = null;
                    }
                    arrayList3.add(nodeConnection2);
                    nodeConnection2.schedulerUpstream.removeDownstream(branchNode2.schedulable);
                    PushNode pushNode2 = nodeConnection2.schedulerUpstream;
                    if (pushNode2.getDepthTracker().snapshotIsDirect) {
                        depthTracker.removeDirectUpstream(pushNode2.getDepthTracker().snapshotDirectDepth);
                    } else {
                        depthTracker.removeIndirectUpstream(pushNode2.getDepthTracker().snapshotIndirectDepth);
                        DepthTracker.updateIndirectRoots$default(depthTracker, null, pushNode2.getDepthTracker().getSnapshotIndirectRoots(), null, 5);
                    }
                }
                MuxNode.BranchNode branchNode3 = new MuxNode.BranchNode(objComponent1);
                ActivationResult activationResultActivate = eventsImpl.activate(evalScope, branchNode3.schedulable);
                if (activationResultActivate != null) {
                    NodeConnection nodeConnection3 = activationResultActivate.connection;
                    boolean z2 = activationResultActivate.needsEval;
                    branchNode3.upstream = nodeConnection3;
                    MutableMapK mutableMapK3 = this.switchedIn;
                    if (mutableMapK3 == null) {
                        mutableMapK3 = null;
                    }
                    mutableMapK3.put(objComponent1, branchNode3);
                    if (z2) {
                        MutableMapK mutableMapK4 = this.upstreamData;
                        if (mutableMapK4 == null) {
                            mutableMapK4 = null;
                        }
                        NodeConnection nodeConnection4 = branchNode3.upstream;
                        if (nodeConnection4 == null) {
                            nodeConnection4 = null;
                        }
                        mutableMapK4.put(objComponent1, nodeConnection4.directUpstream);
                    } else {
                        z = true;
                    }
                    NodeConnection nodeConnection5 = branchNode3.upstream;
                    if (nodeConnection5 == null) {
                        nodeConnection5 = null;
                    }
                    DepthTracker depthTracker2 = nodeConnection5.schedulerUpstream.getDepthTracker();
                    if (depthTracker2.snapshotIsDirect) {
                        depthTracker.addDirectUpstream(depthTracker2.snapshotDirectDepth, null);
                    } else {
                        depthTracker.addIndirectUpstream(depthTracker2.snapshotIndirectDepth, null);
                        DepthTracker.updateIndirectRoots$default(depthTracker, depthTracker2.getSnapshotIndirectRoots(), null, null, 2);
                    }
                }
            }
            int size3 = arrayList3.size();
            for (int i3 = 0; i3 < size3; i3++) {
                ((NodeConnection) arrayList3.get(i3)).schedulerUpstream.scheduleDeactivationIfNeeded(evalScope);
            }
            boolean z3 = depthTracker.snapshotDirectDepth < depthTracker.dirty_directDepth || (!depthTracker.snapshotIsDirect && depthTracker.dirty_depthIsDirect);
            if (z || z3) {
                if (z3) {
                    depthTracker.schedule(evalScope.getCompactor(), this);
                }
                depthTracker.schedule(evalScope.getScheduler(), this);
                return;
            }
        }
        MutableMapK mutableMapK5 = this.upstreamData;
        if (mutableMapK5 == null) {
            mutableMapK5 = null;
        }
        MapK onlyCopy = mutableMapK5.readOnlyCopy();
        MutableMapK mutableMapK6 = this.upstreamData;
        (mutableMapK6 != null ? mutableMapK6 : null).clear();
        int i4 = depthTracker.snapshotDirectDepth;
        int i5 = depthTracker.dirty_directDepth;
        DownstreamSet downstreamSet = this.downstreamSet;
        if (i4 < i5 || (!depthTracker.snapshotIsDirect && depthTracker.dirty_depthIsDirect)) {
            depthTracker.schedule(evalScope.getCompactor(), this);
        } else if (depthTracker.isDirty()) {
            depthTracker.applyChanges(evalScope.getScheduler(), downstreamSet, this);
        }
        if (onlyCopy.isEmpty()) {
            return;
        }
        transactionCache.put(evalScope, onlyCopy);
        if (GraphKt.scheduleAll(downstreamSet, evalScope)) {
            return;
        }
        evalScope.scheduleDeactivation(this);
    }
}
