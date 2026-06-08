package com.android.systemui.kairos.internal;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.kairos.internal.MuxNode;
import com.android.systemui.kairos.internal.store.MutableMapK;
import com.android.systemui.kairos.util.Maybe;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Network implements NetworkScope {
    public SchedulerImpl compactor;
    public ContextScope coroutineScope;
    public ArrayDeque deactivations;
    public DeferScopeImpl deferScopeImpl;
    public volatile long epoch;
    public ArrayDeque fastOutputs;
    public BufferedChannel inputScheduleChan;
    public ArrayDeque muxMovers;
    public Object networkId;
    public ArrayDeque outputDeactivations;
    public HashMap outputsByDispatcher;
    public SchedulerImpl scheduler;
    public TransactionStore transactionStore;

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.Network$runInputScheduler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return Network.this.runInputScheduler(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.Network$scheduleDispatchedOutput$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C06751 implements Function {
        public static final C06751 INSTANCE = new C06751();

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return new ArrayDeque();
        }
    }

    public static final void access$evalDeactivations(Network network) {
        ArrayDeque arrayDeque = network.outputDeactivations;
        ArrayDeque arrayDeque2 = network.deactivations;
        while (!arrayDeque2.isEmpty()) {
            ((PushNode) arrayDeque2.removeLast()).deactivateIfNeeded();
        }
        while (!arrayDeque.isEmpty()) {
            Output output = (Output) arrayDeque.removeFirst();
            NodeConnection nodeConnection = output.upstream;
            if (nodeConnection != null) {
                nodeConnection.schedulerUpstream.removeDownstreamAndDeactivateIfNeeded(output.schedulable);
            }
        }
        if (!arrayDeque2.isEmpty()) {
            throw new IllegalStateException("unexpected lingering deactivations");
        }
        if (!arrayDeque.isEmpty()) {
            throw new IllegalStateException("unexpected lingering output deactivations");
        }
    }

    public static final void access$evalMuxMovers(Network network, EvalScope evalScope) {
        ArrayDeque arrayDeque = network.muxMovers;
        while (!arrayDeque.isEmpty()) {
            MuxDeferredNode muxDeferredNode = (MuxDeferredNode) arrayDeque.removeFirst();
            DepthTracker depthTracker = muxDeferredNode.depthTracker;
            DepthTracker depthTracker2 = muxDeferredNode.depthTracker;
            Iterable<Map.Entry> iterable = muxDeferredNode.patchData;
            if (iterable != null) {
                muxDeferredNode.patchData = null;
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
                for (int i = 0; i < size; i++) {
                    Object obj = arrayList2.get(i);
                    MutableMapK mutableMapK = muxDeferredNode.switchedIn;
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
                            DepthTracker.updateIndirectRoots$default(depthTracker2, null, pushNode.getDepthTracker().getSnapshotIndirectRoots(), null, 5);
                        }
                    }
                }
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Pair pair = (Pair) arrayList.get(i2);
                    Object objComponent1 = pair.component1();
                    EventsImpl eventsImpl = (EventsImpl) pair.component2();
                    MutableMapK mutableMapK2 = muxDeferredNode.switchedIn;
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
                            DepthTracker.updateIndirectRoots$default(depthTracker2, null, pushNode2.getDepthTracker().getSnapshotIndirectRoots(), null, 5);
                        }
                    }
                    MuxNode.BranchNode branchNode3 = new MuxNode.BranchNode(objComponent1);
                    ActivationResult activationResultActivate = eventsImpl.activate(evalScope, branchNode3.schedulable);
                    if (activationResultActivate != null) {
                        branchNode3.upstream = activationResultActivate.connection;
                        MutableMapK mutableMapK3 = muxDeferredNode.switchedIn;
                        if (mutableMapK3 == null) {
                            mutableMapK3 = null;
                        }
                        mutableMapK3.put(objComponent1, branchNode3);
                        NodeConnection nodeConnection3 = branchNode3.upstream;
                        if (nodeConnection3 == null) {
                            nodeConnection3 = null;
                        }
                        DepthTracker depthTracker3 = nodeConnection3.schedulerUpstream.getDepthTracker();
                        if (depthTracker3.snapshotIsDirect) {
                            depthTracker.addDirectUpstream(depthTracker3.snapshotDirectDepth, null);
                        } else {
                            depthTracker.addIndirectUpstream(depthTracker3.snapshotIndirectDepth, null);
                            DepthTracker.updateIndirectRoots$default(depthTracker2, depthTracker3.getSnapshotIndirectRoots(), null, muxDeferredNode, 2);
                        }
                    }
                }
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((NodeConnection) arrayList3.get(i3)).schedulerUpstream.scheduleDeactivationIfNeeded(evalScope);
                }
                SchedulerImpl compactor = evalScope.getCompactor();
                if (depthTracker.isDirty()) {
                    depthTracker.schedule(compactor, muxDeferredNode);
                }
            }
        }
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final SchedulerImpl getCompactor() {
        return this.compactor;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final long getEpoch() {
        return this.epoch;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final Object getNetworkId() {
        return this.networkId;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final SchedulerImpl getScheduler() {
        return this.scheduler;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final TransactionStore getTransactionStore() {
        return this.transactionStore;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x023a, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r3, r6) == r4) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0141, code lost:
    
        if (r1 == r4) goto L130;
     */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02ad A[Catch: all -> 0x0291, LOOP:3: B:173:0x02a7->B:175:0x02ad, LOOP_END, TryCatch #11 {all -> 0x0291, blocks: (B:128:0x0225, B:173:0x02a7, B:175:0x02ad, B:176:0x02bb, B:169:0x02a0, B:170:0x02a3), top: B:225:0x0225 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02cd A[Catch: all -> 0x02f5, TRY_LEAVE, TryCatch #12 {all -> 0x02f5, blocks: (B:92:0x017a, B:94:0x017e, B:96:0x0188, B:97:0x019c, B:131:0x023d, B:139:0x024e, B:148:0x026c, B:157:0x028d, B:158:0x0290, B:177:0x02bc, B:185:0x02cd, B:194:0x02e9, B:195:0x02ec, B:197:0x02ef, B:198:0x02f4, B:186:0x02d3, B:188:0x02d9, B:140:0x0256, B:142:0x025c), top: B:228:0x017a, inners: #0, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02d9 A[Catch: all -> 0x02e3, LOOP:1: B:209:0x02d3->B:188:0x02d9, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x02e3, blocks: (B:186:0x02d3, B:188:0x02d9), top: B:209:0x02d3, outer: #12 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0168 A[PHI: r5 r6 r8 r9 r11 r14
  0x0168: PHI (r5v4 kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator) = 
  (r5v5 kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator)
  (r5v14 kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator)
 binds: [B:87:0x0164, B:77:0x0106] A[DONT_GENERATE, DONT_INLINE]
  0x0168: PHI (r6v4 char) = (r6v17 char), (r6v0 char) binds: [B:87:0x0164, B:77:0x0106] A[DONT_GENERATE, DONT_INLINE]
  0x0168: PHI (r8v5 java.lang.String) = (r8v9 java.lang.String), (r8v0 java.lang.String) binds: [B:87:0x0164, B:77:0x0106] A[DONT_GENERATE, DONT_INLINE]
  0x0168: PHI (r9v5 long) = (r9v10 long), (r9v0 long) binds: [B:87:0x0164, B:77:0x0106] A[DONT_GENERATE, DONT_INLINE]
  0x0168: PHI (r11v6 int) = (r11v11 int), (r11v0 int) binds: [B:87:0x0164, B:77:0x0106] A[DONT_GENERATE, DONT_INLINE]
  0x0168: PHI (r14v8 java.util.List) = (r14v9 java.util.List), (r14v16 java.util.List) binds: [B:87:0x0164, B:77:0x0106] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0176  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:150:0x0271 -> B:154:0x0280). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:152:0x027b -> B:154:0x0280). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:153:0x027d -> B:154:0x0280). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:206:0x0308 -> B:86:0x0158). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object runInputScheduler(kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 793
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.Network.runInputScheduler(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleDeactivation(PushNode pushNode) {
        this.deactivations.addLast(pushNode);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleDispatchedOutput(CoroutineDispatcher coroutineDispatcher, BuildScopeImpl$$ExternalSyntheticLambda3 buildScopeImpl$$ExternalSyntheticLambda3) {
        HashMap map = this.outputsByDispatcher;
        if (coroutineDispatcher == null) {
            coroutineDispatcher = Dispatchers.Unconfined;
        }
        ((ArrayDeque) map.computeIfAbsent(coroutineDispatcher, C06751.INSTANCE)).addLast(buildScopeImpl$$ExternalSyntheticLambda3);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleMuxMover(MuxDeferredNode muxDeferredNode) {
        this.muxMovers.addLast(muxDeferredNode);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleOutput(Output output) {
        this.fastOutputs.addLast(output);
    }

    public final CompletableDeferredImpl transaction(Function1 function1) {
        ContextScope contextScope = this.coroutineScope;
        Job job = JobKt.getJob(contextScope.coroutineContext);
        CompletableDeferredImpl completableDeferredImpl = new CompletableDeferredImpl(true);
        completableDeferredImpl.initParentJob(job);
        if (!CoroutineScopeKt.isActive(contextScope)) {
            completableDeferredImpl.cancel(null);
            return completableDeferredImpl;
        }
        BufferedChannel bufferedChannel = this.inputScheduleChan;
        ScheduledAction scheduledAction = new ScheduledAction();
        scheduledAction.onResult = completableDeferredImpl;
        scheduledAction.onStartTransaction = function1;
        scheduledAction.result = Maybe.Absent.INSTANCE;
        VarHandle.storeStoreFence();
        bufferedChannel.mo2676trySendJP2dKIU(scheduledAction);
        return completableDeferredImpl;
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleDeactivation(Output output) {
        this.outputDeactivations.addLast(output);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final Network getNetwork() {
        return this;
    }
}
