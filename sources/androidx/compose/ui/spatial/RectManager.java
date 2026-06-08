package androidx.compose.ui.spatial;

import android.os.Handler;
import android.os.Trace;
import androidx.collection.IntObjectMapKt;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableObjectList;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Actual_androidKt;
import androidx.compose.ui.Actual_androidKt$$ExternalSyntheticLambda0;
import androidx.compose.ui.geometry.MutableRect;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.platform.GraphicsLayerOwnerLayer;
import androidx.compose.ui.spatial.ThrottledCallbacks;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RectManager {
    public final MutableRect cachedRect;
    public final MutableObjectList callbacks;
    public final Function0 dispatchLambda;
    public Actual_androidKt$$ExternalSyntheticLambda0 dispatchToken;
    public boolean isDirty;
    public boolean isFragmented;
    public boolean isScreenOrWindowDirty;
    public final RectList rects;
    public long scheduledDispatchDeadline;
    public final ThrottledCallbacks throttledCallbacks;

    public RectManager() {
        RectList rectList = new RectList();
        rectList.items = new long[192];
        rectList.stack = new long[192];
        this.rects = rectList;
        ThrottledCallbacks throttledCallbacks = new ThrottledCallbacks();
        throttledCallbacks.rectChangedMap = IntObjectMapKt.mutableIntObjectMapOf();
        throttledCallbacks.minDebounceDeadline = -1L;
        throttledCallbacks.windowOffset = 0L;
        throttledCallbacks.screenOffset = 0L;
        VarHandle.storeStoreFence();
        this.throttledCallbacks = throttledCallbacks;
        this.callbacks = new MutableObjectList();
        this.scheduledDispatchDeadline = -1L;
        this.dispatchLambda = new Function0() { // from class: androidx.compose.ui.spatial.RectManager$dispatchLambda$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                RectManager rectManager = this.this$0;
                rectManager.dispatchToken = null;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    rectManager.dispatchCallbacks();
                    Trace.endSection();
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            }
        };
        this.cachedRect = new MutableRect();
    }

    /* JADX INFO: renamed from: outerToInnerOffset-Bjo55l4, reason: not valid java name */
    public static long m648outerToInnerOffsetBjo55l4(LayoutNode layoutNode) {
        float[] fArrM637getMatrixsQKQjiQ;
        int iM651access$analyzeComponents58bKbWc;
        NodeChain nodeChain = layoutNode.nodes;
        NodeCoordinator nodeCoordinator = nodeChain.outerCoordinator;
        NodeCoordinator nodeCoordinator2 = nodeChain.innerCoordinator;
        long jM754plusNvtHpc = 0;
        while (nodeCoordinator2 != null && nodeCoordinator2 != nodeCoordinator) {
            OwnedLayer ownedLayer = nodeCoordinator2.layer;
            jM754plusNvtHpc = IntOffsetKt.m754plusNvtHpc(jM754plusNvtHpc, nodeCoordinator2.position);
            nodeCoordinator2 = nodeCoordinator2.wrappedBy;
            if (ownedLayer != null && (iM651access$analyzeComponents58bKbWc = RectManagerKt.m651access$analyzeComponents58bKbWc((fArrM637getMatrixsQKQjiQ = ((GraphicsLayerOwnerLayer) ownedLayer).m637getMatrixsQKQjiQ()))) != 3) {
                if ((iM651access$analyzeComponents58bKbWc & 2) == 0) {
                    return 9223372034707292159L;
                }
                jM754plusNvtHpc = Matrix.m451mapMKHz9U(jM754plusNvtHpc, fArrM637getMatrixsQKQjiQ);
            }
        }
        return IntOffsetKt.m755roundk4lQ0M(jM754plusNvtHpc);
    }

    public final void dispatchCallbacks() {
        boolean z;
        long j;
        long j2;
        long j3;
        long j4;
        long jM652debounceEntryb8qMvQI;
        long[] jArr;
        long[] jArr2;
        int i;
        long j5;
        Object[] objArr;
        long j6;
        Handler handler = Actual_androidKt.handler;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.isDirty;
        boolean z3 = z2 || this.isScreenOrWindowDirty;
        RectList rectList = this.rects;
        boolean z4 = true;
        ThrottledCallbacks throttledCallbacks = this.throttledCallbacks;
        if (z2) {
            this.isDirty = false;
            MutableObjectList mutableObjectList = this.callbacks;
            Object[] objArr2 = mutableObjectList.content;
            int i2 = mutableObjectList._size;
            for (int i3 = 0; i3 < i2; i3++) {
                ((Function0) objArr2[i3]).invoke();
            }
            long[] jArr3 = rectList.items;
            int i4 = rectList.itemsSize;
            int i5 = 0;
            while (i5 < jArr3.length - 2 && i5 < i4) {
                long j7 = jArr3[i5 + 2];
                boolean z5 = z4;
                int i6 = i4;
                if ((((int) (j7 >> 61)) & 1) != 0) {
                    long j8 = jArr3[i5];
                    long j9 = jArr3[i5 + 1];
                    ThrottledCallbacks.Entry entry = (ThrottledCallbacks.Entry) throttledCallbacks.rectChangedMap.get(((int) j7) & 67108863);
                    while (entry != null) {
                        boolean z6 = z3;
                        long j10 = entry.lastInvokeMillis;
                        long j11 = entry.debounceMillis;
                        boolean z7 = jCurrentTimeMillis - j10 >= 0 ? z5 : false;
                        boolean z8 = j11 == 0 ? z5 : false;
                        entry.topLeft = j8;
                        entry.bottomRight = j9;
                        if (z7 && z8) {
                            long j12 = j9;
                            entry.lastUninvokedFireMillis = -1L;
                            entry.lastInvokeMillis = jCurrentTimeMillis;
                            entry.m654fire9b9wPM(j8, j12, throttledCallbacks.windowOffset, throttledCallbacks.screenOffset, throttledCallbacks.viewToWindowMatrix);
                            j6 = j12;
                        } else {
                            j6 = j9;
                            if (!z8) {
                                entry.lastUninvokedFireMillis = jCurrentTimeMillis;
                                long j13 = throttledCallbacks.minDebounceDeadline;
                                long j14 = j11 + jCurrentTimeMillis;
                                if (j13 > 0 && j14 < j13) {
                                    throttledCallbacks.minDebounceDeadline = j13;
                                }
                            }
                        }
                        entry = entry.next;
                        z3 = z6;
                        j9 = j6;
                    }
                }
                i5 += 3;
                z3 = z3;
                z4 = z5;
                i4 = i6;
            }
            z = z3;
            long[] jArr4 = rectList.items;
            int i7 = rectList.itemsSize;
            for (int i8 = 0; i8 < jArr4.length - 2 && i8 < i7; i8 += 3) {
                int i9 = i8 + 2;
                jArr4[i9] = jArr4[i9] & (-2305843009213693953L);
            }
        } else {
            z = z3;
        }
        if (this.isScreenOrWindowDirty) {
            this.isScreenOrWindowDirty = false;
            long j15 = throttledCallbacks.windowOffset;
            long j16 = throttledCallbacks.screenOffset;
            j = jCurrentTimeMillis;
            float[] fArr = throttledCallbacks.viewToWindowMatrix;
            MutableIntObjectMap mutableIntObjectMap = throttledCallbacks.rectChangedMap;
            Object[] objArr3 = mutableIntObjectMap.values;
            long[] jArr5 = mutableIntObjectMap.metadata;
            j2 = 128;
            int length = jArr5.length - 2;
            if (length >= 0) {
                int i10 = length;
                int i11 = 0;
                while (true) {
                    long j17 = jArr5[i11];
                    long[] jArr6 = jArr5;
                    ThrottledCallbacks throttledCallbacks2 = throttledCallbacks;
                    if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8 - ((~(i11 - i10)) >>> 31);
                        long j18 = j17;
                        int i13 = 0;
                        while (i13 < i12) {
                            if ((j18 & 255) < 128) {
                                ThrottledCallbacks.Entry entry2 = (ThrottledCallbacks.Entry) objArr3[(i11 << 3) + i13];
                                while (entry2 != null) {
                                    Object[] objArr4 = objArr3;
                                    ThrottledCallbacks.Entry entry3 = entry2;
                                    throttledCallbacks2.m653fireWY9HvpM(entry3, j15, j16, fArr, j);
                                    entry2 = entry3.next;
                                    objArr3 = objArr4;
                                }
                            }
                            j18 >>= 8;
                            i13++;
                            throttledCallbacks2 = throttledCallbacks2;
                            objArr3 = objArr3;
                        }
                        objArr = objArr3;
                        throttledCallbacks = throttledCallbacks2;
                        if (i12 != 8) {
                            break;
                        }
                    } else {
                        objArr = objArr3;
                        throttledCallbacks = throttledCallbacks2;
                    }
                    int i14 = i10;
                    if (i11 == i14) {
                        break;
                    }
                    i11++;
                    i10 = i14;
                    objArr3 = objArr;
                    jArr5 = jArr6;
                }
            }
        } else {
            j = jCurrentTimeMillis;
            j2 = 128;
        }
        if (z) {
            long j19 = throttledCallbacks.windowOffset;
            long j20 = throttledCallbacks.screenOffset;
            float[] fArr2 = throttledCallbacks.viewToWindowMatrix;
            ThrottledCallbacks.Entry entry4 = throttledCallbacks.globalChangeEntries;
            if (entry4 != null) {
                for (ThrottledCallbacks.Entry entry5 = entry4; entry5 != null; entry5 = entry5.next) {
                    LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(entry5.node);
                    long j21 = layoutNodeRequireLayoutNode.offsetFromRoot;
                    long j22 = layoutNodeRequireLayoutNode.lastSize;
                    entry5.topLeft = j21;
                    entry5.bottomRight = (((long) (((int) (j21 & 4294967295L)) + ((int) (j22 & 4294967295L)))) & 4294967295L) | (((long) (((int) (j21 >> 32)) + ((int) (j22 >> 32)))) << 32);
                    throttledCallbacks = throttledCallbacks;
                    throttledCallbacks.m653fireWY9HvpM(entry5, j19, j20, fArr2, j);
                }
            }
        }
        ThrottledCallbacks throttledCallbacks3 = throttledCallbacks;
        if (this.isFragmented) {
            this.isFragmented = false;
            long[] jArr7 = rectList.items;
            int i15 = rectList.itemsSize;
            long[] jArr8 = rectList.stack;
            int i16 = 0;
            for (int i17 = 0; i17 < jArr7.length - 2 && i16 < jArr8.length - 2 && i17 < i15; i17 += 3) {
                int i18 = i17 + 2;
                if (jArr7[i18] != 2305843009213693951L) {
                    jArr8[i16] = jArr7[i17];
                    jArr8[i16 + 1] = jArr7[i17 + 1];
                    jArr8[i16 + 2] = jArr7[i18];
                    i16 += 3;
                }
            }
            rectList.itemsSize = i16;
            rectList.items = jArr8;
            rectList.stack = jArr7;
        }
        if (throttledCallbacks3.minDebounceDeadline > j) {
            return;
        }
        long j23 = throttledCallbacks3.windowOffset;
        long j24 = throttledCallbacks3.screenOffset;
        float[] fArr3 = throttledCallbacks3.viewToWindowMatrix;
        MutableIntObjectMap mutableIntObjectMap2 = throttledCallbacks3.rectChangedMap;
        Object[] objArr5 = mutableIntObjectMap2.values;
        long[] jArr9 = mutableIntObjectMap2.metadata;
        int length2 = jArr9.length - 2;
        if (length2 >= 0) {
            int i19 = 0;
            long j25 = Long.MAX_VALUE;
            while (true) {
                long j26 = jArr9[i19];
                j3 = j23;
                if ((((~j26) << 7) & j26 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i20 = 8;
                    int i21 = 8 - ((~(i19 - length2)) >>> 31);
                    jM652debounceEntryb8qMvQI = j25;
                    long j27 = j26;
                    int i22 = 0;
                    while (i22 < i21) {
                        if ((j27 & 255) < j2) {
                            ThrottledCallbacks.Entry entry6 = (ThrottledCallbacks.Entry) objArr5[(i19 << 3) + i22];
                            while (entry6 != null) {
                                int i23 = i21;
                                ThrottledCallbacks.Entry entry7 = entry6;
                                long j28 = j;
                                i20 = i20;
                                jArr9 = jArr9;
                                jM652debounceEntryb8qMvQI = ThrottledCallbacks.m652debounceEntryb8qMvQI(entry7, j3, j24, fArr3, j28, jM652debounceEntryb8qMvQI);
                                j = j28;
                                entry6 = entry7.next;
                                i21 = i23;
                            }
                            int i24 = i20;
                            jArr2 = jArr9;
                            i = i24;
                            j5 = j;
                        } else {
                            int i25 = i20;
                            jArr2 = jArr9;
                            i = i25;
                            j5 = j;
                        }
                        int i26 = i21;
                        j27 >>= i;
                        i22++;
                        long[] jArr10 = jArr2;
                        i20 = i;
                        jArr9 = jArr10;
                        j = j5;
                        i21 = i26;
                    }
                    int i27 = i20;
                    jArr = jArr9;
                    j4 = j;
                    if (i21 != i27) {
                        break;
                    } else {
                        j25 = jM652debounceEntryb8qMvQI;
                    }
                } else {
                    jArr = jArr9;
                    j4 = j;
                }
                if (i19 == length2) {
                    jM652debounceEntryb8qMvQI = j25;
                    break;
                }
                i19++;
                j = j4;
                jArr9 = jArr;
                j23 = j3;
            }
        } else {
            j3 = j23;
            j4 = j;
            jM652debounceEntryb8qMvQI = Long.MAX_VALUE;
        }
        ThrottledCallbacks.Entry entry8 = throttledCallbacks3.globalChangeEntries;
        if (entry8 != null) {
            long jM652debounceEntryb8qMvQI2 = jM652debounceEntryb8qMvQI;
            for (ThrottledCallbacks.Entry entry9 = entry8; entry9 != null; entry9 = entry9.next) {
                jM652debounceEntryb8qMvQI2 = ThrottledCallbacks.m652debounceEntryb8qMvQI(entry9, j3, j24, fArr3, j4, jM652debounceEntryb8qMvQI2);
            }
            jM652debounceEntryb8qMvQI = jM652debounceEntryb8qMvQI2;
        }
        throttledCallbacks3.minDebounceDeadline = jM652debounceEntryb8qMvQI == Long.MAX_VALUE ? -1L : jM652debounceEntryb8qMvQI;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e7  */
    /* JADX INFO: renamed from: insertOrUpdateTransformedNode-70tqf50, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m649insertOrUpdateTransformedNode70tqf50(androidx.compose.ui.node.LayoutNode r21, long r22, boolean r24) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.spatial.RectManager.m649insertOrUpdateTransformedNode70tqf50(androidx.compose.ui.node.LayoutNode, long, boolean):void");
    }

    public final void insertOrUpdateTransformedNodeSubhierarchy(LayoutNode layoutNode) {
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
            m649insertOrUpdateTransformedNode70tqf50(layoutNode2, layoutNode2.nodes.outerCoordinator.position, false);
            insertOrUpdateTransformedNodeSubhierarchy(layoutNode2);
        }
    }

    public final void invalidateCallbacksFor(LayoutNode layoutNode) {
        this.isDirty = true;
        int i = layoutNode.semanticsId & 67108863;
        RectList rectList = this.rects;
        long[] jArr = rectList.items;
        int i2 = rectList.itemsSize;
        int i3 = 0;
        while (true) {
            if (i3 >= jArr.length - 2 || i3 >= i2) {
                break;
            }
            int i4 = i3 + 2;
            long j = jArr[i4];
            if ((((int) j) & 67108863) == i) {
                jArr[i4] = 2305843009213693952L | j;
                break;
            }
            i3 += 3;
        }
        Actual_androidKt$$ExternalSyntheticLambda0 actual_androidKt$$ExternalSyntheticLambda0 = this.dispatchToken;
        boolean z = actual_androidKt$$ExternalSyntheticLambda0 != null;
        long j2 = this.throttledCallbacks.minDebounceDeadline;
        if (j2 >= 0 || !z) {
            if (this.scheduledDispatchDeadline == j2 && z) {
                return;
            }
            if (actual_androidKt$$ExternalSyntheticLambda0 != null) {
                Handler handler = Actual_androidKt.handler;
                Actual_androidKt.handler.removeCallbacks(actual_androidKt$$ExternalSyntheticLambda0);
            }
            Handler handler2 = Actual_androidKt.handler;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j2, ((long) 16) + jCurrentTimeMillis);
            this.scheduledDispatchDeadline = jMax;
            Actual_androidKt$$ExternalSyntheticLambda0 actual_androidKt$$ExternalSyntheticLambda02 = new Actual_androidKt$$ExternalSyntheticLambda0();
            actual_androidKt$$ExternalSyntheticLambda02.f$0 = this.dispatchLambda;
            VarHandle.storeStoreFence();
            Actual_androidKt.handler.postDelayed(actual_androidKt$$ExternalSyntheticLambda02, jMax - jCurrentTimeMillis);
            this.dispatchToken = actual_androidKt$$ExternalSyntheticLambda02;
        }
    }

    public final void onLayoutLayerPositionalPropertiesChanged(LayoutNode layoutNode) {
        long jM648outerToInnerOffsetBjo55l4 = m648outerToInnerOffsetBjo55l4(layoutNode);
        if (IntOffset.m750equalsimpl0(jM648outerToInnerOffsetBjo55l4, 9223372034707292159L)) {
            insertOrUpdateTransformedNodeSubhierarchy(layoutNode);
            return;
        }
        layoutNode.outerToInnerOffset = jM648outerToInnerOffsetBjo55l4;
        layoutNode.outerToInnerOffsetDirty = false;
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
            m650onLayoutPositionChanged70tqf50(layoutNode2, layoutNode2.nodes.outerCoordinator.position, false);
        }
        invalidateCallbacksFor(layoutNode);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x020e  */
    /* JADX INFO: renamed from: onLayoutPositionChanged-70tqf50, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m650onLayoutPositionChanged70tqf50(androidx.compose.ui.node.LayoutNode r32, long r33, boolean r35) {
        /*
            Method dump skipped, instruction units count: 561
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.spatial.RectManager.m650onLayoutPositionChanged70tqf50(androidx.compose.ui.node.LayoutNode, long, boolean):void");
    }

    public final void remove(LayoutNode layoutNode) {
        int i = layoutNode.semanticsId & 67108863;
        RectList rectList = this.rects;
        long[] jArr = rectList.items;
        int i2 = rectList.itemsSize;
        int i3 = 0;
        while (true) {
            if (i3 >= jArr.length - 2 || i3 >= i2) {
                break;
            }
            int i4 = i3 + 2;
            if ((((int) jArr[i4]) & 67108863) == i) {
                jArr[i3] = -1;
                jArr[i3 + 1] = -1;
                jArr[i4] = 2305843009213693951L;
                break;
            }
            i3 += 3;
        }
        this.isDirty = true;
        this.isFragmented = true;
    }
}
