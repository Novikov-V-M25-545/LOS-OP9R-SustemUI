package androidx.compose.runtime;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Recomposer$recompositionRunner$2$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Recomposer f$0;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r19, java.lang.Object r20) {
        /*
            r18 = this;
            r0 = r18
            androidx.compose.runtime.Recomposer r0 = r0.f$0
            r1 = r19
            java.util.Set r1 = (java.util.Set) r1
            r2 = r20
            androidx.compose.runtime.snapshots.Snapshot r2 = (androidx.compose.runtime.snapshots.Snapshot) r2
            java.lang.Object r2 = r0.stateLock
            monitor-enter(r2)
            kotlinx.coroutines.flow.StateFlowImpl r3 = r0._state     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L6d
            androidx.compose.runtime.Recomposer$State r3 = (androidx.compose.runtime.Recomposer.State) r3     // Catch: java.lang.Throwable -> L6d
            androidx.compose.runtime.Recomposer$State r4 = androidx.compose.runtime.Recomposer.State.Idle     // Catch: java.lang.Throwable -> L6d
            int r3 = r3.compareTo(r4)     // Catch: java.lang.Throwable -> L6d
            if (r3 < 0) goto La4
            androidx.collection.MutableScatterSet r3 = r0.snapshotInvalidations     // Catch: java.lang.Throwable -> L6d
            boolean r4 = r1 instanceof androidx.compose.runtime.collection.ScatterSetWrapper     // Catch: java.lang.Throwable -> L6d
            r5 = 1
            if (r4 == 0) goto L7d
            androidx.compose.runtime.collection.ScatterSetWrapper r1 = (androidx.compose.runtime.collection.ScatterSetWrapper) r1     // Catch: java.lang.Throwable -> L6d
            androidx.collection.MutableScatterSet r1 = r1.set     // Catch: java.lang.Throwable -> L6d
            java.lang.Object[] r4 = r1.elements     // Catch: java.lang.Throwable -> L6d
            long[] r1 = r1.metadata     // Catch: java.lang.Throwable -> L6d
            int r6 = r1.length     // Catch: java.lang.Throwable -> L6d
            int r6 = r6 + (-2)
            if (r6 < 0) goto L9f
            r7 = 0
            r8 = r7
        L35:
            r9 = r1[r8]     // Catch: java.lang.Throwable -> L6d
            long r11 = ~r9     // Catch: java.lang.Throwable -> L6d
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L78
            int r11 = r8 - r6
            int r11 = ~r11     // Catch: java.lang.Throwable -> L6d
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r7
        L4f:
            if (r13 >= r11) goto L76
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L72
            int r14 = r8 << 3
            int r14 = r14 + r13
            r14 = r4[r14]     // Catch: java.lang.Throwable -> L6d
            boolean r15 = r14 instanceof androidx.compose.runtime.snapshots.StateObjectImpl     // Catch: java.lang.Throwable -> L6d
            if (r15 == 0) goto L6f
            r15 = r14
            androidx.compose.runtime.snapshots.StateObjectImpl r15 = (androidx.compose.runtime.snapshots.StateObjectImpl) r15     // Catch: java.lang.Throwable -> L6d
            boolean r15 = r15.m340isReadInh_f27i8$runtime(r5)     // Catch: java.lang.Throwable -> L6d
            if (r15 != 0) goto L6f
            goto L72
        L6d:
            r0 = move-exception
            goto Lb2
        L6f:
            r3.add(r14)     // Catch: java.lang.Throwable -> L6d
        L72:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L4f
        L76:
            if (r11 != r12) goto L9f
        L78:
            if (r8 == r6) goto L9f
            int r8 = r8 + 1
            goto L35
        L7d:
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L6d
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L6d
        L83:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> L6d
            if (r4 == 0) goto L9f
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> L6d
            boolean r6 = r4 instanceof androidx.compose.runtime.snapshots.StateObjectImpl     // Catch: java.lang.Throwable -> L6d
            if (r6 == 0) goto L9b
            r6 = r4
            androidx.compose.runtime.snapshots.StateObjectImpl r6 = (androidx.compose.runtime.snapshots.StateObjectImpl) r6     // Catch: java.lang.Throwable -> L6d
            boolean r6 = r6.m340isReadInh_f27i8$runtime(r5)     // Catch: java.lang.Throwable -> L6d
            if (r6 != 0) goto L9b
            goto L83
        L9b:
            r3.add(r4)     // Catch: java.lang.Throwable -> L6d
            goto L83
        L9f:
            kotlinx.coroutines.CancellableContinuation r0 = r0.deriveStateLocked()     // Catch: java.lang.Throwable -> L6d
            goto La5
        La4:
            r0 = 0
        La5:
            monitor-exit(r2)
            if (r0 == 0) goto Laf
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            kotlinx.coroutines.CancellableContinuationImpl r0 = (kotlinx.coroutines.CancellableContinuationImpl) r0
            r0.resumeWith(r1)
        Laf:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lb2:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer$recompositionRunner$2$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
