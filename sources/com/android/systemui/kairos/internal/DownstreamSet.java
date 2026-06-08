package com.android.systemui.kairos.internal;

import androidx.collection.MutableScatterSet;
import com.android.systemui.kairos.internal.Schedulable;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DownstreamSet {
    public final MutableScatterSet outputs = new MutableScatterSet(0);
    public final ArrayList stateWriters = new ArrayList(0);
    public final MutableScatterSet muxMovers = new MutableScatterSet(0);
    public final MutableScatterSet nodes = new MutableScatterSet(0);

    public final void add(Schedulable schedulable) {
        if (schedulable instanceof Schedulable.S) {
            this.stateWriters.add(((Schedulable.S) schedulable).state);
            return;
        }
        if (schedulable instanceof Schedulable.M) {
            this.muxMovers.add(((Schedulable.M) schedulable).muxMover);
        } else if (schedulable instanceof Schedulable.N) {
            this.nodes.add(((Schedulable.N) schedulable).node);
        } else {
            if (!(schedulable instanceof Schedulable.O)) {
                throw new NoWhenBranchMatchedException();
            }
            this.outputs.add(((Schedulable.O) schedulable).output);
        }
    }

    public final void adjustDirectUpstream(SchedulerImpl schedulerImpl, int i, int i2) {
        MutableScatterSet mutableScatterSet = this.nodes;
        Object[] objArr = mutableScatterSet.elements;
        long[] jArr = mutableScatterSet.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j = jArr[i3];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8 - ((~(i3 - length)) >>> 31);
                for (int i5 = 0; i5 < i4; i5++) {
                    if ((255 & j) < 128) {
                        ((SchedulableNode) objArr[(i3 << 3) + i5]).adjustDirectUpstream(schedulerImpl, i, i2);
                    }
                    j >>= 8;
                }
                if (i4 != 8) {
                    return;
                }
            }
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void adjustIndirectUpstream(com.android.systemui.kairos.internal.SchedulerImpl r26, int r27, int r28, androidx.collection.MutableScatterSet r29, androidx.collection.MutableScatterSet r30) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.DownstreamSet.adjustIndirectUpstream(com.android.systemui.kairos.internal.SchedulerImpl, int, int, androidx.collection.MutableScatterSet, androidx.collection.MutableScatterSet):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [int] */
    /* JADX WARN: Type inference failed for: r11v7 */
    public final void moveDirectUpstreamToIndirect(int i, int i2, MutableScatterSet mutableScatterSet, SchedulerImpl schedulerImpl) {
        int i3;
        long j;
        char c;
        long j2;
        long[] jArr;
        int i4;
        int i5;
        long[] jArr2;
        int i6;
        int i7;
        int i8;
        MutableScatterSet mutableScatterSet2 = this.nodes;
        Object[] objArr = mutableScatterSet2.elements;
        long[] jArr3 = mutableScatterSet2.metadata;
        int i9 = 2;
        int length = jArr3.length - 2;
        int i10 = 8;
        boolean z = false;
        if (length >= 0) {
            int i11 = 0;
            j = 255;
            while (true) {
                long j3 = jArr3[i11];
                c = 7;
                j2 = -9187201950435737472L;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j3 & 255) < 128) {
                            i8 = i9;
                            ((SchedulableNode) objArr[(i11 << 3) + i13]).moveDirectUpstreamToIndirect(i, i2, mutableScatterSet, schedulerImpl);
                        } else {
                            i8 = i9;
                        }
                        j3 >>= 8;
                        i13++;
                        i9 = i8;
                    }
                    i3 = i9;
                    if (i12 != 8) {
                        break;
                    }
                } else {
                    i3 = i9;
                }
                if (i11 == length) {
                    break;
                }
                i11++;
                i9 = i3;
            }
        } else {
            i3 = 2;
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
        }
        MutableScatterSet mutableScatterSet3 = this.muxMovers;
        Object[] objArr2 = mutableScatterSet3.elements;
        long[] jArr4 = mutableScatterSet3.metadata;
        int length2 = jArr4.length - 2;
        if (length2 < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j4 = jArr4[i14];
            if ((((~j4) << c) & j4 & j2) != j2) {
                int i15 = 8 - ((~(i14 - length2)) >>> 31);
                for (?? r11 = z; r11 < i15; r11++) {
                    if ((j4 & j) < 128) {
                        MuxDeferredNode muxDeferredNode = (MuxDeferredNode) objArr2[(i14 << 3) + r11];
                        DepthTracker depthTracker = muxDeferredNode.depthTracker;
                        i6 = i10;
                        jArr2 = jArr4;
                        i7 = i3;
                        if (DepthTracker.updateIndirectRoots$default(muxDeferredNode.depthTracker, mutableScatterSet, null, muxDeferredNode, i7) | depthTracker.setIsIndirectRoot(z) | depthTracker.addIndirectUpstream(i2, null)) {
                            depthTracker.schedule(schedulerImpl, muxDeferredNode);
                        }
                    } else {
                        jArr2 = jArr4;
                        i6 = i10;
                        i7 = i3;
                    }
                    j4 >>= i6;
                    i3 = i7;
                    i10 = i6;
                    z = false;
                    jArr4 = jArr2;
                }
                jArr = jArr4;
                i4 = i10;
                i5 = i3;
                if (i15 != i4) {
                    return;
                }
            } else {
                jArr = jArr4;
                i4 = i10;
                i5 = i3;
            }
            if (i14 == length2) {
                return;
            }
            i14++;
            i3 = i5;
            i10 = i4;
            z = false;
            jArr4 = jArr;
        }
    }

    public final void moveIndirectUpstreamToDirect(int i, int i2, MutableScatterSet mutableScatterSet, SchedulerImpl schedulerImpl) {
        long j;
        long j2;
        long j3;
        char c;
        char c2;
        MutableScatterSet mutableScatterSet2 = this.nodes;
        Object[] objArr = mutableScatterSet2.elements;
        long[] jArr = mutableScatterSet2.metadata;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            j = 128;
            j2 = 255;
            while (true) {
                long j4 = jArr[i3];
                char c3 = 7;
                j3 = -9187201950435737472L;
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j4 & 255) < 128) {
                            c2 = c3;
                            ((SchedulableNode) objArr[(i3 << 3) + i5]).moveIndirectUpstreamToDirect(i, i2, mutableScatterSet, schedulerImpl);
                        } else {
                            c2 = c3;
                        }
                        j4 >>= 8;
                        i5++;
                        c3 = c2;
                    }
                    c = c3;
                    if (i4 != 8) {
                        break;
                    }
                } else {
                    c = 7;
                }
                if (i3 == length) {
                    break;
                } else {
                    i3++;
                }
            }
        } else {
            j = 128;
            j2 = 255;
            j3 = -9187201950435737472L;
            c = 7;
        }
        MutableScatterSet mutableScatterSet3 = this.muxMovers;
        Object[] objArr2 = mutableScatterSet3.elements;
        long[] jArr2 = mutableScatterSet3.metadata;
        int length2 = jArr2.length - 2;
        if (length2 < 0) {
            return;
        }
        int i6 = 0;
        while (true) {
            long j5 = jArr2[i6];
            if ((((~j5) << c) & j5 & j3) != j3) {
                int i7 = 8 - ((~(i6 - length2)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((j5 & j2) < j) {
                        MuxDeferredNode muxDeferredNode = (MuxDeferredNode) objArr2[(i6 << 3) + i8];
                        boolean zUpdateIndirectRoots$default = DepthTracker.updateIndirectRoots$default(muxDeferredNode.depthTracker, null, mutableScatterSet, null, 5);
                        DepthTracker depthTracker = muxDeferredNode.depthTracker;
                        if (zUpdateIndirectRoots$default | depthTracker.removeIndirectUpstream(i) | depthTracker.setIsIndirectRoot(true)) {
                            depthTracker.schedule(schedulerImpl, muxDeferredNode);
                        }
                    }
                    j5 >>= 8;
                }
                if (i7 != 8) {
                    return;
                }
            }
            if (i6 == length2) {
                return;
            } else {
                i6++;
            }
        }
    }

    public final void remove(Schedulable schedulable) {
        if (schedulable instanceof Schedulable.S) {
            throw new IllegalStateException("WTF: latches are never removed");
        }
        if (schedulable instanceof Schedulable.M) {
            this.muxMovers.remove(((Schedulable.M) schedulable).muxMover);
        } else if (schedulable instanceof Schedulable.N) {
            this.nodes.remove(((Schedulable.N) schedulable).node);
        } else {
            if (!(schedulable instanceof Schedulable.O)) {
                throw new NoWhenBranchMatchedException();
            }
            this.outputs.remove(((Schedulable.O) schedulable).output);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void removeDirectUpstream(com.android.systemui.kairos.internal.SchedulerImpl r26, int r27) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.DownstreamSet.removeDirectUpstream(com.android.systemui.kairos.internal.SchedulerImpl, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void removeIndirectUpstream(com.android.systemui.kairos.internal.SchedulerImpl r27, int r28, androidx.collection.MutableScatterSet r29) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.DownstreamSet.removeIndirectUpstream(com.android.systemui.kairos.internal.SchedulerImpl, int, androidx.collection.MutableScatterSet):void");
    }
}
