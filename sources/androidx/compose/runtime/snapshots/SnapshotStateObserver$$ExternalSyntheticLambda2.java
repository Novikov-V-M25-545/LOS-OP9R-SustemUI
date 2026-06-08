package androidx.compose.runtime.snapshots;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnapshotStateObserver$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ SnapshotStateObserver f$0;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke() {
        /*
            r20 = this;
            r0 = r20
            androidx.compose.runtime.snapshots.SnapshotStateObserver r1 = r0.f$0
        L4:
            java.lang.Object r2 = r1.observedScopeMapsLock
            monitor-enter(r2)
            boolean r0 = r1.sendingNotifications     // Catch: java.lang.Throwable -> L7d
            if (r0 != 0) goto L82
            r0 = 1
            r1.sendingNotifications = r0     // Catch: java.lang.Throwable -> L7d
            androidx.compose.runtime.collection.MutableVector r0 = r1.observedScopeMaps     // Catch: java.lang.Throwable -> L77
            java.lang.Object[] r4 = r0.content     // Catch: java.lang.Throwable -> L77
            int r0 = r0.size     // Catch: java.lang.Throwable -> L77
            r5 = 0
        L15:
            if (r5 >= r0) goto L79
            r6 = r4[r5]     // Catch: java.lang.Throwable -> L77
            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r6 = (androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap) r6     // Catch: java.lang.Throwable -> L77
            androidx.collection.MutableScatterSet r7 = r6.invalidated     // Catch: java.lang.Throwable -> L77
            kotlin.jvm.functions.Function1 r6 = r6.onChanged     // Catch: java.lang.Throwable -> L77
            java.lang.Object[] r8 = r7.elements     // Catch: java.lang.Throwable -> L77
            long[] r9 = r7.metadata     // Catch: java.lang.Throwable -> L77
            int r10 = r9.length     // Catch: java.lang.Throwable -> L77
            int r10 = r10 + (-2)
            if (r10 < 0) goto L6f
            r11 = 0
        L29:
            r12 = r9[r11]     // Catch: java.lang.Throwable -> L77
            long r14 = ~r12     // Catch: java.lang.Throwable -> L77
            r16 = 7
            long r14 = r14 << r16
            long r14 = r14 & r12
            r16 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r14 = r14 & r16
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 == 0) goto L6a
            int r14 = r11 - r10
            int r14 = ~r14     // Catch: java.lang.Throwable -> L77
            int r14 = r14 >>> 31
            r15 = 8
            int r14 = 8 - r14
            r3 = 0
        L46:
            if (r3 >= r14) goto L67
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r12 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L5e
            int r16 = r11 << 3
            int r16 = r16 + r3
            r17 = r15
            r15 = r8[r16]     // Catch: java.lang.Throwable -> L77
            r6.invoke(r15)     // Catch: java.lang.Throwable -> L77
            goto L60
        L5e:
            r17 = r15
        L60:
            long r12 = r12 >> r17
            int r3 = r3 + 1
            r15 = r17
            goto L46
        L67:
            r3 = r15
            if (r14 != r3) goto L6f
        L6a:
            if (r11 == r10) goto L6f
            int r11 = r11 + 1
            goto L29
        L6f:
            r7.clear()     // Catch: java.lang.Throwable -> L77
            int r5 = r5 + 1
            goto L15
        L75:
            r3 = 0
            goto L7f
        L77:
            r0 = move-exception
            goto L75
        L79:
            r3 = 0
            r1.sendingNotifications = r3     // Catch: java.lang.Throwable -> L7d
            goto L82
        L7d:
            r0 = move-exception
            goto L8c
        L7f:
            r1.sendingNotifications = r3     // Catch: java.lang.Throwable -> L7d
            throw r0     // Catch: java.lang.Throwable -> L7d
        L82:
            monitor-exit(r2)
            boolean r0 = r1.drainChanges()
            if (r0 != 0) goto L4
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L8c:
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateObserver$$ExternalSyntheticLambda2.invoke():java.lang.Object");
    }
}
