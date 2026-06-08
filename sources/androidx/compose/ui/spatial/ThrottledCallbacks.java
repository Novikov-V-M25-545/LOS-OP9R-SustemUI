package androidx.compose.ui.spatial;

import androidx.collection.MutableIntObjectMap;
import androidx.compose.ui.layout.OnLayoutRectChangedNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.IntOffsetKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ThrottledCallbacks {
    public Entry globalChangeEntries;
    public long minDebounceDeadline;
    public MutableIntObjectMap rectChangedMap;
    public long screenOffset;
    public float[] viewToWindowMatrix;
    public long windowOffset;
    public long windowSize;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Entry {
        public long bottomRight;
        public Function1 callback;
        public long debounceMillis;
        public int id;
        public long lastInvokeMillis;
        public long lastUninvokedFireMillis;
        public Entry next;
        public OnLayoutRectChangedNode node;
        public /* synthetic */ ThrottledCallbacks this$0;
        public long topLeft;

        /* JADX INFO: renamed from: fire-9b-9wPM, reason: not valid java name */
        public final void m654fire9b9wPM(long j, long j2, long j3, long j4, float[] fArr) {
            RelativeLayoutBounds relativeLayoutBounds;
            OnLayoutRectChangedNode onLayoutRectChangedNode = this.node;
            long j5 = this.this$0.windowSize;
            NodeCoordinator nodeCoordinatorM576requireCoordinator64DMado = DelegatableNodeKt.m576requireCoordinator64DMado(onLayoutRectChangedNode, 2);
            LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(onLayoutRectChangedNode);
            boolean zIsPlaced = layoutNodeRequireLayoutNode.isPlaced();
            NodeChain nodeChain = layoutNodeRequireLayoutNode.nodes;
            if (!zIsPlaced) {
                relativeLayoutBounds = null;
            } else if (nodeChain.outerCoordinator != nodeCoordinatorM576requireCoordinator64DMado) {
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L);
                long j6 = nodeCoordinatorM576requireCoordinator64DMado.measuredSize;
                NodeCoordinator nodeCoordinator = nodeChain.outerCoordinator;
                nodeCoordinator.getClass();
                long jM755roundk4lQ0M = IntOffsetKt.m755roundk4lQ0M(nodeCoordinator.mo553localPositionOfS_NoaFU(nodeCoordinatorM576requireCoordinator64DMado, jFloatToRawIntBits, true));
                relativeLayoutBounds = new RelativeLayoutBounds(jM755roundk4lQ0M, (((long) (((int) (jM755roundk4lQ0M & 4294967295L)) + ((int) (j6 & 4294967295L)))) & 4294967295L) | (((long) (((int) (jM755roundk4lQ0M >> 32)) + ((int) (j6 >> 32)))) << 32), j3, j4, j5, fArr, onLayoutRectChangedNode);
            } else {
                relativeLayoutBounds = new RelativeLayoutBounds(j, j2, j3, j4, j5, fArr, onLayoutRectChangedNode);
            }
            if (relativeLayoutBounds == null) {
                return;
            }
            this.callback.invoke(relativeLayoutBounds);
        }

        public final void unregister() {
            ThrottledCallbacks throttledCallbacks = this.this$0;
            MutableIntObjectMap mutableIntObjectMap = throttledCallbacks.rectChangedMap;
            int i = this.id;
            Entry entry = (Entry) mutableIntObjectMap.remove(i);
            if (entry != null) {
                if (entry.equals(this)) {
                    Entry entry2 = this.next;
                    this.next = null;
                    if (entry2 != null) {
                        int iFindAbsoluteInsertIndex = mutableIntObjectMap.findAbsoluteInsertIndex(i);
                        Object[] objArr = mutableIntObjectMap.values;
                        Object obj = objArr[iFindAbsoluteInsertIndex];
                        mutableIntObjectMap.keys[iFindAbsoluteInsertIndex] = i;
                        objArr[iFindAbsoluteInsertIndex] = entry2;
                        return;
                    }
                    return;
                }
                int iFindAbsoluteInsertIndex2 = mutableIntObjectMap.findAbsoluteInsertIndex(i);
                Object[] objArr2 = mutableIntObjectMap.values;
                Object obj2 = objArr2[iFindAbsoluteInsertIndex2];
                mutableIntObjectMap.keys[iFindAbsoluteInsertIndex2] = i;
                objArr2[iFindAbsoluteInsertIndex2] = entry;
                while (true) {
                    Entry entry3 = entry.next;
                    if (entry3 == null) {
                        break;
                    }
                    if (entry3 == this) {
                        entry.next = this.next;
                        this.next = null;
                        return;
                    }
                    entry = entry3;
                }
            }
            Entry entry4 = throttledCallbacks.globalChangeEntries;
            if (entry4 == this) {
                throttledCallbacks.globalChangeEntries = entry4.next;
                this.next = null;
                return;
            }
            Entry entry5 = entry4 != null ? entry4.next : null;
            while (true) {
                Entry entry6 = entry4;
                entry4 = entry5;
                if (entry4 == null) {
                    return;
                }
                if (entry4 == this) {
                    if (entry6 != null) {
                        entry6.next = entry4.next;
                    }
                    this.next = null;
                    return;
                }
                entry5 = entry4.next;
            }
        }
    }

    /* JADX INFO: renamed from: debounceEntry-b8qMvQI, reason: not valid java name */
    public static long m652debounceEntryb8qMvQI(Entry entry, long j, long j2, float[] fArr, long j3, long j4) {
        long j5 = entry.debounceMillis;
        if (j5 > 0) {
            long j6 = entry.lastUninvokedFireMillis;
            if (j6 > 0) {
                if (j3 - j6 <= j5) {
                    return Math.min(j4, j6 + j5);
                }
                entry.lastInvokeMillis = j3;
                entry.lastUninvokedFireMillis = -1L;
                entry.m654fire9b9wPM(entry.topLeft, entry.bottomRight, j, j2, fArr);
                return j4;
            }
        }
        return j4;
    }

    /* JADX INFO: renamed from: fire-WY9HvpM, reason: not valid java name */
    public final void m653fireWY9HvpM(Entry entry, long j, long j2, float[] fArr, long j3) {
        long j4 = entry.lastInvokeMillis;
        long j5 = entry.debounceMillis;
        boolean z = j3 - j4 > 0;
        boolean z2 = j5 == 0;
        entry.lastUninvokedFireMillis = j3;
        if (z && z2) {
            entry.lastInvokeMillis = j3;
            entry.m654fire9b9wPM(entry.topLeft, entry.bottomRight, j, j2, fArr);
        }
        if (z2) {
            return;
        }
        long j6 = this.minDebounceDeadline;
        long j7 = j3 + j5;
        if (j6 <= 0 || j7 >= j6) {
            return;
        }
        this.minDebounceDeadline = j6;
    }
}
