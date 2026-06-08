package com.android.systemui.kairos.internal;

import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ObjectIntMapKt;
import androidx.collection.ScatterSetKt;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.kairos.internal.MuxLifecycleState;
import com.android.systemui.kairos.internal.util.Bag;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BiFunction;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DepthTracker {
    public boolean dirty_depthIsDirect;
    public int dirty_directDepth;
    public int dirty_indirectDepth;
    public final Bag dirty_indirectUpstreamRoots;
    public boolean dirty_isIndirectRoot;
    public int snapshotDirectDepth;
    public int snapshotIndirectDepth;
    public boolean snapshotIsDirect;
    public boolean snapshotIsIndirectRoot;
    public final MutableScatterSet _snapshotIndirectRoots = new MutableScatterSet();
    public final MutableScatterSet indirectAdditions = new MutableScatterSet();
    public final MutableScatterSet indirectRemovals = new MutableScatterSet();
    public final TreeMap dirty_directUpstreamDepths = new TreeMap();
    public final TreeMap dirty_indirectUpstreamDepths = new TreeMap();

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.DepthTracker$addDirectUpstream$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements BiFunction {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Integer num = (Integer) obj2;
            if (num == null) {
                return null;
            }
            int iIntValue = num.intValue() - 1;
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (iIntValue > 0) {
                return numValueOf;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.DepthTracker$addDirectUpstream$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements BiFunction {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Integer num = (Integer) obj2;
            return Integer.valueOf(num != null ? 1 + num.intValue() : 1);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.DepthTracker$addIndirectUpstream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C06711 implements BiFunction {
        public static final C06711 INSTANCE = new C06711();

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Integer num = (Integer) obj2;
            if (num == null) {
                return null;
            }
            int iIntValue = num.intValue() - 1;
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (iIntValue > 0) {
                return numValueOf;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.DepthTracker$addIndirectUpstream$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C06722 implements BiFunction {
        public static final C06722 INSTANCE = new C06722();

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Integer num = (Integer) obj2;
            return Integer.valueOf(num != null ? 1 + num.intValue() : 1);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.DepthTracker$removeDirectUpstream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C06731 implements BiFunction {
        public static final C06731 INSTANCE = new C06731();

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Integer num = (Integer) obj2;
            if (num == null) {
                return null;
            }
            int iIntValue = num.intValue() - 1;
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (iIntValue > 0) {
                return numValueOf;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.kairos.internal.DepthTracker$removeIndirectUpstream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C06741 implements BiFunction {
        public static final C06741 INSTANCE = new C06741();

        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            Integer num = (Integer) obj2;
            if (num == null) {
                return null;
            }
            int iIntValue = num.intValue() - 1;
            Integer numValueOf = Integer.valueOf(iIntValue);
            if (iIntValue > 0) {
                return numValueOf;
            }
            return null;
        }
    }

    public DepthTracker() {
        MutableObjectIntMap mutableObjectIntMap = ObjectIntMapKt.EmptyObjectIntMap;
        MutableObjectIntMap mutableObjectIntMap2 = new MutableObjectIntMap();
        Bag bag = new Bag();
        bag.intMap = mutableObjectIntMap2;
        VarHandle.storeStoreFence();
        this.dirty_indirectUpstreamRoots = bag;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.collection.MutableScatterSet applyRemovalDiff(androidx.collection.MutableScatterSet r14, androidx.collection.MutableScatterSet r15) {
        /*
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto L7
            return r15
        L7:
            androidx.collection.MutableScatterSet r0 = androidx.collection.ScatterSetKt.EmptyScatterSet
            androidx.collection.MutableScatterSet r0 = new androidx.collection.MutableScatterSet
            r0.<init>()
            java.lang.Object[] r1 = r15.elements
            long[] r15 = r15.metadata
            int r2 = r15.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L57
            r3 = 0
            r4 = r3
        L19:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L52
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L33:
            if (r9 >= r7) goto L50
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4c
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            boolean r11 = r14.remove(r10)
            if (r11 != 0) goto L4c
            r0.add(r10)
        L4c:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L33
        L50:
            if (r7 != r8) goto L57
        L52:
            if (r4 == r2) goto L57
            int r4 = r4 + 1
            goto L19
        L57:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.DepthTracker.applyRemovalDiff(androidx.collection.MutableScatterSet, androidx.collection.MutableScatterSet):androidx.collection.MutableScatterSet");
    }

    public static /* synthetic */ boolean updateIndirectRoots$default(DepthTracker depthTracker, MutableScatterSet mutableScatterSet, MutableScatterSet mutableScatterSet2, MuxDeferredNode muxDeferredNode, int i) {
        if ((i & 1) != 0) {
            mutableScatterSet = null;
        }
        if ((i & 2) != 0) {
            mutableScatterSet2 = null;
        }
        if ((i & 4) != 0) {
            muxDeferredNode = null;
        }
        return depthTracker.updateIndirectRoots(mutableScatterSet, mutableScatterSet2, muxDeferredNode);
    }

    public final boolean addDirectUpstream(int i, Integer num) {
        if (num != null) {
            this.dirty_directUpstreamDepths.compute(num, AnonymousClass1.INSTANCE);
        }
        this.dirty_directUpstreamDepths.compute(Integer.valueOf(i), AnonymousClass2.INSTANCE);
        return recalcDepth();
    }

    public final boolean addIndirectUpstream(int i, Integer num) {
        if (num != null && num.intValue() == i) {
            return false;
        }
        if (num != null) {
            this.dirty_indirectUpstreamDepths.compute(num, C06711.INSTANCE);
        }
        this.dirty_indirectUpstreamDepths.compute(Integer.valueOf(i), C06722.INSTANCE);
        return recalcIndirDepth();
    }

    public final void applyChanges(SchedulerImpl schedulerImpl, DownstreamSet downstreamSet, MuxNode muxNode) {
        if (this.dirty_depthIsDirect) {
            if (this.snapshotIsDirect) {
                int i = this.snapshotDirectDepth;
                reset(muxNode instanceof MuxDeferredNode ? (MuxDeferredNode) muxNode : null);
                downstreamSet.adjustDirectUpstream(schedulerImpl, i, this.dirty_directDepth);
                return;
            } else {
                int i2 = this.snapshotIndirectDepth;
                MutableScatterSet snapshotIndirectRoots = getSnapshotIndirectRoots();
                reset(muxNode instanceof MuxDeferredNode ? (MuxDeferredNode) muxNode : null);
                downstreamSet.moveIndirectUpstreamToDirect(i2, this.dirty_directDepth, snapshotIndirectRoots, schedulerImpl);
                return;
            }
        }
        Bag bag = this.dirty_indirectUpstreamRoots;
        if (bag.intMap._size == 0 && !this.dirty_isIndirectRoot) {
            muxNode.lifecycle.lifecycleState = MuxLifecycleState.Dead.INSTANCE;
            if (this.snapshotIsDirect) {
                downstreamSet.removeDirectUpstream(schedulerImpl, this.snapshotDirectDepth);
                return;
            } else {
                downstreamSet.removeIndirectUpstream(schedulerImpl, this.snapshotIndirectDepth, getSnapshotIndirectRoots());
                return;
            }
        }
        if (this.snapshotIsDirect) {
            int i3 = this.snapshotDirectDepth;
            MutableScatterSet mutableScatterSet = ScatterSetKt.EmptyScatterSet;
            MutableScatterSet mutableScatterSet2 = new MutableScatterSet();
            bag.addAllKeysTo(mutableScatterSet2);
            if (this.dirty_isIndirectRoot) {
                mutableScatterSet2.add((MuxDeferredNode) muxNode);
            }
            reset(muxNode instanceof MuxDeferredNode ? (MuxDeferredNode) muxNode : null);
            downstreamSet.moveDirectUpstreamToIndirect(i3, this.dirty_indirectDepth, mutableScatterSet2, schedulerImpl);
            return;
        }
        int i4 = this.snapshotIndirectDepth;
        boolean z = this.snapshotIsIndirectRoot;
        MutableScatterSet mutableScatterSet3 = ScatterSetKt.EmptyScatterSet;
        MutableScatterSet mutableScatterSet4 = new MutableScatterSet();
        mutableScatterSet4.plusAssign(this.indirectRemovals);
        if (z && !this.dirty_isIndirectRoot) {
            mutableScatterSet4.add((MuxDeferredNode) muxNode);
        }
        MutableScatterSet mutableScatterSet5 = new MutableScatterSet();
        mutableScatterSet5.plusAssign(this.indirectAdditions);
        if (!z && this.dirty_isIndirectRoot) {
            mutableScatterSet5.add((MuxDeferredNode) muxNode);
        }
        reset(muxNode instanceof MuxDeferredNode ? (MuxDeferredNode) muxNode : null);
        downstreamSet.adjustIndirectUpstream(schedulerImpl, i4, this.dirty_indirectDepth, mutableScatterSet4, mutableScatterSet5);
    }

    public final MutableScatterSet getSnapshotIndirectRoots() {
        MutableScatterSet mutableScatterSet = this._snapshotIndirectRoots;
        DepthTracker$$ExternalSyntheticLambda0 depthTracker$$ExternalSyntheticLambda0 = new DepthTracker$$ExternalSyntheticLambda0();
        depthTracker$$ExternalSyntheticLambda0.f$0 = mutableScatterSet;
        VarHandle.storeStoreFence();
        MutableScatterSet mutableScatterSet2 = ScatterSetKt.EmptyScatterSet;
        MutableScatterSet mutableScatterSet3 = new MutableScatterSet();
        depthTracker$$ExternalSyntheticLambda0.invoke(mutableScatterSet3);
        return mutableScatterSet3;
    }

    public final boolean isDirty() {
        return this.snapshotIsDirect ? (this.dirty_depthIsDirect && this.snapshotDirectDepth == this.dirty_directDepth) ? false : true : this.dirty_depthIsDirect || this.snapshotIsIndirectRoot != this.dirty_isIndirectRoot || this.snapshotIndirectDepth != this.dirty_indirectDepth || this.indirectAdditions.isNotEmpty() || this.indirectRemovals.isNotEmpty();
    }

    public final boolean recalcDepth() {
        Map.Entry entryLastEntry = this.dirty_directUpstreamDepths.lastEntry();
        int iIntValue = entryLastEntry != null ? ((Integer) entryLastEntry.getKey()).intValue() + 1 : 0;
        boolean z = !this.dirty_directUpstreamDepths.isEmpty();
        boolean z2 = this.dirty_depthIsDirect != z;
        this.dirty_depthIsDirect = z;
        boolean z3 = iIntValue != this.dirty_directDepth;
        this.dirty_directDepth = iIntValue;
        return z3 | z2;
    }

    public final boolean recalcIndirDepth() {
        Map.Entry entryLastEntry = this.dirty_indirectUpstreamDepths.lastEntry();
        boolean z = false;
        int iIntValue = entryLastEntry != null ? ((Integer) entryLastEntry.getKey()).intValue() + 1 : 0;
        if (!this.dirty_depthIsDirect && !this.dirty_isIndirectRoot && iIntValue != this.dirty_indirectDepth) {
            z = true;
        }
        this.dirty_indirectDepth = iIntValue;
        return z;
    }

    public final boolean removeDirectUpstream(int i) {
        this.dirty_directUpstreamDepths.compute(Integer.valueOf(i), C06731.INSTANCE);
        return recalcDepth();
    }

    public final boolean removeIndirectUpstream(int i) {
        this.dirty_indirectUpstreamDepths.compute(Integer.valueOf(i), C06741.INSTANCE);
        return recalcIndirDepth();
    }

    public final void reset(MuxDeferredNode muxDeferredNode) {
        MutableScatterSet mutableScatterSet = this.indirectRemovals;
        MutableScatterSet mutableScatterSet2 = this._snapshotIndirectRoots;
        this.snapshotIsDirect = this.dirty_depthIsDirect;
        this.snapshotDirectDepth = this.dirty_directDepth;
        this.snapshotIndirectDepth = this.dirty_indirectDepth;
        MutableScatterSet mutableScatterSet3 = this.indirectAdditions;
        if (mutableScatterSet3.isNotEmpty() || mutableScatterSet.isNotEmpty() || this.snapshotIsIndirectRoot != this.dirty_isIndirectRoot) {
            mutableScatterSet2.clear();
            this.dirty_indirectUpstreamRoots.addAllKeysTo(mutableScatterSet2);
            if (this.dirty_isIndirectRoot) {
                muxDeferredNode.getClass();
                mutableScatterSet2.add(muxDeferredNode);
            }
        }
        this.snapshotIsIndirectRoot = this.dirty_isIndirectRoot;
        mutableScatterSet3.clear();
        mutableScatterSet.clear();
    }

    public final void schedule(SchedulerImpl schedulerImpl, MuxNode muxNode) {
        if (this.dirty_depthIsDirect) {
            int i = this.dirty_directDepth;
            if (((Boolean) schedulerImpl.enqueue.invoke(muxNode)).booleanValue()) {
                schedulerImpl.scheduledQ.add(new Pair(Integer.valueOf(i), muxNode));
                return;
            }
            return;
        }
        int i2 = this.dirty_indirectDepth + ConstraintSet.Layout.UNSET_GONE_MARGIN;
        if (((Boolean) schedulerImpl.enqueue.invoke(muxNode)).booleanValue()) {
            schedulerImpl.scheduledQ.add(new Pair(Integer.valueOf(i2), muxNode));
        }
    }

    public final boolean setIsIndirectRoot(boolean z) {
        if (z == this.dirty_isIndirectRoot) {
            return false;
        }
        this.dirty_isIndirectRoot = z;
        return !this.dirty_depthIsDirect;
    }

    public final String toString() {
        return "DepthTracker(sIsDirect=" + this.snapshotIsDirect + ", sDirectDepth=" + this.snapshotDirectDepth + ", sIndirectDepth=" + this.snapshotIndirectDepth + ", sIndirectRoots=" + getSnapshotIndirectRoots() + ", dIsIndirectRoot=" + this.dirty_isIndirectRoot + ", dDirectDepths=" + this.dirty_directUpstreamDepths + ", dIndirectDepths=" + this.dirty_indirectUpstreamDepths + ", dIndirectRoots=" + this.dirty_indirectUpstreamRoots + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0175 A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean updateIndirectRoots(androidx.collection.MutableScatterSet r29, androidx.collection.MutableScatterSet r30, com.android.systemui.kairos.internal.MuxDeferredNode r31) {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.DepthTracker.updateIndirectRoots(androidx.collection.MutableScatterSet, androidx.collection.MutableScatterSet, com.android.systemui.kairos.internal.MuxDeferredNode):boolean");
    }
}
