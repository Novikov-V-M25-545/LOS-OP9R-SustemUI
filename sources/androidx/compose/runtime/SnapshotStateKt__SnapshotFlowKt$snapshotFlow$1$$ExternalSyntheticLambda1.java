package androidx.compose.runtime;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.BufferedChannel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ BufferedChannel f$0;

    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r18, java.lang.Object r19) {
        /*
            r17 = this;
            r0 = r17
            kotlinx.coroutines.channels.BufferedChannel r0 = r0.f$0
            r1 = r18
            java.util.Set r1 = (java.util.Set) r1
            r2 = r19
            androidx.compose.runtime.snapshots.Snapshot r2 = (androidx.compose.runtime.snapshots.Snapshot) r2
            boolean r2 = r1 instanceof androidx.compose.runtime.collection.ScatterSetWrapper
            r3 = 4
            if (r2 == 0) goto L63
            r2 = r1
            androidx.compose.runtime.collection.ScatterSetWrapper r2 = (androidx.compose.runtime.collection.ScatterSetWrapper) r2
            androidx.collection.MutableScatterSet r2 = r2.set
            java.lang.Object[] r4 = r2.elements
            long[] r2 = r2.metadata
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L91
            r6 = 0
            r7 = r6
        L21:
            r8 = r2[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L5e
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L3b:
            if (r12 >= r10) goto L5c
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L58
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            boolean r14 = r13 instanceof androidx.compose.runtime.snapshots.StateObjectImpl
            if (r14 == 0) goto L8e
            androidx.compose.runtime.snapshots.StateObjectImpl r13 = (androidx.compose.runtime.snapshots.StateObjectImpl) r13
            boolean r13 = r13.m340isReadInh_f27i8$runtime(r3)
            if (r13 == 0) goto L58
            goto L8e
        L58:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L3b
        L5c:
            if (r10 != r11) goto L91
        L5e:
            if (r7 == r5) goto L91
            int r7 = r7 + 1
            goto L21
        L63:
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r4 = r2 instanceof java.util.Collection
            if (r4 == 0) goto L74
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L74
            goto L91
        L74:
            java.util.Iterator r2 = r2.iterator()
        L78:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L91
            java.lang.Object r4 = r2.next()
            boolean r5 = r4 instanceof androidx.compose.runtime.snapshots.StateObjectImpl
            if (r5 == 0) goto L8e
            androidx.compose.runtime.snapshots.StateObjectImpl r4 = (androidx.compose.runtime.snapshots.StateObjectImpl) r4
            boolean r4 = r4.m340isReadInh_f27i8$runtime(r3)
            if (r4 == 0) goto L78
        L8e:
            r0.mo2676trySendJP2dKIU(r1)
        L91:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$$ExternalSyntheticLambda1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
